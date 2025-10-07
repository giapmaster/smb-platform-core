package com.giaphd.core.smb.module.system.framework.sms.core.client.impl;

import static com.giaphd.core.smb.framework.common.util.collection.CollectionUtils.convertList;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.stream.Collectors;

import com.giaphd.core.smb.framework.common.core.KeyValue;
import com.giaphd.core.smb.framework.common.util.collection.MapUtils;
import com.giaphd.core.smb.framework.common.util.http.HttpUtils;
import com.giaphd.core.smb.framework.common.util.json.JsonUtils;
import com.giaphd.core.smb.module.system.framework.sms.core.client.dto.SmsReceiveRespDTO;
import com.giaphd.core.smb.module.system.framework.sms.core.client.dto.SmsSendRespDTO;
import com.giaphd.core.smb.module.system.framework.sms.core.client.dto.SmsTemplateRespDTO;
import com.giaphd.core.smb.module.system.framework.sms.core.enums.SmsTemplateAuditStatusEnum;
import com.giaphd.core.smb.module.system.framework.sms.core.property.SmsChannelProperties;
import com.google.common.annotations.VisibleForTesting;

import cn.hutool.core.date.format.FastDateFormat;
import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.crypto.SecureUtil;
import cn.hutool.crypto.digest.DigestUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;

/**
 * Alibaba SMS client implementation class
 *
 * @author zzf
 * @since 2021/1/25 14:17
 */
@Slf4j
public class AliyunSmsClient extends AbstractSmsClient {

    private static final String URL = "https://dysmsapi.aliyuncs.com";
    private static final String HOST = "dysmsapi.aliyuncs.com";
    private static final String VERSION = "2017-05-25";

    private static final String RESPONSE_CODE_SUCCESS = "OK";

    public AliyunSmsClient(SmsChannelProperties properties) {
        super(properties);
        Assert.notEmpty(properties.getApiKey(), "apiKey Can't be empty");
        Assert.notEmpty(properties.getApiSecret(), "apiSecret Can't be empty");
    }

    @Override
    public SmsSendRespDTO sendSms(Long sendLogId, String mobile, String apiTemplateId,
                                  List<KeyValue<String, Object>> templateParams) throws Throwable {
        Assert.notBlank(properties.getSignature(), "Short messagesignCan't be empty");
        // 1. Execute a request
        // Reference link https://api.aliyun.com/document/Dysmsapi/2017-05-25/SendSms
        TreeMap<String, Object> queryParam = new TreeMap<>();
        queryParam.put("PhoneNumbers", mobile);
        queryParam.put("SignName", properties.getSignature());
        queryParam.put("TemplateCode", apiTemplateId);
        queryParam.put("TemplateParam", JsonUtils.toJsonString(MapUtils.convertMap(templateParams)));
        queryParam.put("OutId", sendLogId);
        JSONObject response = request("SendSms", queryParam);

        // 2. Resolution request
        return new SmsSendRespDTO()
                .setSuccess(Objects.equals(response.getStr("Code"), RESPONSE_CODE_SUCCESS))
                .setSerialNo(response.getStr("BizId"))
                .setApiRequestId(response.getStr("RequestId"))
                .setApiCode(response.getStr("Code"))
                .setApiMsg(response.getStr("Message"));
    }

    @Override
    public List<SmsReceiveRespDTO> parseSmsReceiveStatus(String text) {
        JSONArray statuses = JSONUtil.parseArray(text);
        // Field reference https://help.aliyun.com/zh/sms/developer-reference/smsreport-2
        return convertList(statuses, status -> {
            JSONObject statusObj = (JSONObject) status;
            return new SmsReceiveRespDTO()
                    .setSuccess(statusObj.getBool("success")) // Whether the reception is successful
                    .setErrorCode(statusObj.getStr("err_code")) // Status Report Code
                    .setErrorMsg(statusObj.getStr("err_msg")) // Status Report Description
                    .setMobile(statusObj.getStr("phone_number")) // Phone number
                    .setReceiveTime(statusObj.getLocalDateTime("report_time", null)) // Status Report Time
                    .setSerialNo(statusObj.getStr("biz_id")) // Send serial number
                    .setLogId(statusObj.getLong("out_id")); // User Serial Number
        });
    }

    @Override
    public SmsTemplateRespDTO getSmsTemplate(String apiTemplateId) throws Throwable {
        // 1. Execute a request
        // Reference link https://api.aliyun.com/document/Dysmsapi/2017-05-25/QuerySmsTemplate
        TreeMap<String, Object> queryParam = new TreeMap<>();
        queryParam.put("TemplateCode", apiTemplateId);
        JSONObject response = request("QuerySmsTemplate", queryParam);

        // 2.1 Request failed
        String code = response.getStr("Code");
        if (ObjectUtil.notEqual(code, RESPONSE_CODE_SUCCESS)) {
            log.error("[getSmsTemplate][Template number({}) Incorrect response({})]", apiTemplateId, response);
            return null;
        }
        // 2.2 Request succeeded
        return new SmsTemplateRespDTO()
                .setId(response.getStr("TemplateCode"))
                .setContent(response.getStr("TemplateContent"))
                .setAuditStatus(convertSmsTemplateAuditStatus(response.getInt("TemplateStatus")))
                .setAuditReason(response.getStr("Reason"));
    }

    @VisibleForTesting
    @SuppressWarnings("EnhancedSwitchMigration")
    Integer convertSmsTemplateAuditStatus(Integer templateStatus) {
        switch (templateStatus) {
            case 0: return SmsTemplateAuditStatusEnum.CHECKING.getStatus();
            case 1: return SmsTemplateAuditStatusEnum.SUCCESS.getStatus();
            case 2: return SmsTemplateAuditStatusEnum.FAIL.getStatus();
            default: throw new IllegalArgumentException(String.format("Unknown audit status(%d)", templateStatus));
        }
    }

    /**
     * Request a Alibaba Cloud SMS
     *
     * @see <a href="https://help.aliyun.com/zh/sdk/product-overview/v3-request-structure-and-signature">V3 Version request body&Signing mechanism</>
     * @param apiName Requested API name
     * @param queryParams Request parameters
     * @return Request result
     */
    private JSONObject request(String apiName, TreeMap<String, Object> queryParams) {
        // 1. Request parameters
        String queryString = queryParams.entrySet().stream()
                .map(entry -> percentCode(entry.getKey()) + "=" + percentCode(String.valueOf(entry.getValue())))
                .collect(Collectors.joining("&"));

        // 2. ask Body
        String requestBody = ""; // Short message API for RPC interface,query parameters exist uri splicing, so request body If there are no special requirements，set upSetfornull
        String hashedRequestPayload = DigestUtil.sha256Hex(requestBody);

        // 3.1 ask Header
        TreeMap<String, String> headers = new TreeMap<>();
        headers.put("host", HOST);
        headers.put("x-acs-version", VERSION);
        headers.put("x-acs-action", apiName);
        headers.put("x-acs-date", FastDateFormat.getInstance("yyyy-MM-dd'T'HH:mm:ss'Z'", TimeZone.getTimeZone("GMT")).format(new Date()));
        headers.put("x-acs-signature-nonce", IdUtil.randomUUID());
        headers.put("x-acs-content-sha256", hashedRequestPayload);

        // 3.2 Build a signature Header
        StringBuilder canonicalHeaders = new StringBuilder(); // Constructmakeaskhead，Multiple standardized message headers，according toAccording toinformationheadname（lower case）ofCharactersymbolgenerationcodeSuresequencebyLiftsequenceRowListbackSplicingexistonerise
        StringBuilder signedHeadersBuilder = new StringBuilder(); // alreadysigninformationheadList，manyindivualaskheadname（lower case）Arrange in ascending order and in English semicolon（;) Separation
        headers.entrySet().stream().filter(entry -> entry.getKey().toLowerCase().startsWith("x-acs-")
                        || "host".equalsIgnoreCase(entry.getKey())
                        || "content-type".equalsIgnoreCase(entry.getKey()))
                .sorted(Map.Entry.comparingByKey()).forEach(entry -> {
                    String lowerKey = entry.getKey().toLowerCase();
                    canonicalHeaders.append(lowerKey).append(":").append(String.valueOf(entry.getValue()).trim()).append("\n");
                    signedHeadersBuilder.append(lowerKey).append(";");
                });
        String signedHeaders = signedHeadersBuilder.substring(0, signedHeadersBuilder.length() - 1);

        // 4. Build Authorization sign
        String canonicalRequest = "POST" + "\n" +
                "/" + "\n" +
                queryString + "\n" +
                canonicalHeaders + "\n" +
                signedHeaders + "\n" +
                hashedRequestPayload;
        String hashedCanonicalRequest = DigestUtil.sha256Hex(canonicalRequest);
        String stringToSign = "ACS3-HMAC-SHA256" + "\n" + hashedCanonicalRequest;
        String signature = SecureUtil.hmacSha256(properties.getApiSecret()).digestHex(stringToSign); // calculatesign
        headers.put("Authorization", "ACS3-HMAC-SHA256" + " " + "Credential=" + properties.getApiKey()
                + ", " + "SignedHeaders=" + signedHeaders + ", " + "Signature=" + signature);

        // 5. hairriseask
        String responseBody = HttpUtils.post(URL + "Tree" + queryString, headers, requestBody);
        return JSONUtil.parseObj(responseBody);
    }

    /**
     * Make a specified string URL Encode and replace specific characters to matchURLCoding specifications
     *
     * @param str Need to do URL Encoded string
     * @return Encoded string
     */
    @SneakyThrows
    private static String percentCode(String str) {
        Assert.notNull(str, "str Can't be empty");
        return HttpUtils.encodeUtf8(str)
                .replace("+", "%20") // Add a sign "+" quiltforChangefor "%20"
                .replace("*", "%2A") // Asterisk "*" quiltforChangefor "%2A"
                .replace("%7E", "~"); // Wave "%7E" quiltforChangefor "~"
    }

}
