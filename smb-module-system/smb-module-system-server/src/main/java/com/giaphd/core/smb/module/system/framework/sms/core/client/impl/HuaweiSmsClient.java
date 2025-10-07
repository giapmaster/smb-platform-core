package com.giaphd.core.smb.module.system.framework.sms.core.client.impl;

import static cn.hutool.crypto.digest.DigestUtil.sha256Hex;
import static com.giaphd.core.smb.framework.common.util.collection.CollectionUtils.convertList;

import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import java.util.TreeMap;

import com.giaphd.core.smb.framework.common.core.KeyValue;
import com.giaphd.core.smb.framework.common.util.http.HttpUtils;
import com.giaphd.core.smb.framework.common.util.json.JsonUtils;
import com.giaphd.core.smb.module.system.framework.sms.core.client.dto.SmsReceiveRespDTO;
import com.giaphd.core.smb.module.system.framework.sms.core.client.dto.SmsSendRespDTO;
import com.giaphd.core.smb.module.system.framework.sms.core.client.dto.SmsTemplateRespDTO;
import com.giaphd.core.smb.module.system.framework.sms.core.enums.SmsTemplateAuditStatusEnum;
import com.giaphd.core.smb.module.system.framework.sms.core.property.SmsChannelProperties;

import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.date.format.FastDateFormat;
import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.SecureUtil;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import lombok.extern.slf4j.Slf4j;

/**
 * Implementation class of Huawei SMS client
 *
 * @author scholar
 * @since 2024/6/02 11:55
 */
@Slf4j
public class HuaweiSmsClient extends AbstractSmsClient {

    private static final String URL = "https://smsapi.cn-north-4.myhuaweicloud.com:443/sms/batchSendSms/v1";//APPAccess address+Interface accessURI
    private static final String HOST = "smsapi.cn-north-4.myhuaweicloud.com:443";
    private static final String SIGNEDHEADERS = "content-type;host;x-sdk-date";

    private static final String RESPONSE_CODE_SUCCESS = "000000";

    public HuaweiSmsClient(SmsChannelProperties properties) {
        super(properties);
        Assert.notEmpty(properties.getApiKey(), "apiKey Can't be empty");
        Assert.notEmpty(properties.getApiSecret(), "apiSecret Can't be empty");
        validateSender(properties);
    }

    /**
     * Parameter verification of Huawei Cloud sender Channel number
     *
     * The reason is: When verifying that Huawei Cloud sends text messages, additional parameters are needed sender
     *
     * Solution: Considering that the original one is not destroyed apiKey + apiSecret The structure of secretId Spliced ​​to apiKey In the field, the format is "secretId sdkAppId"。
     *
     * @param properties Configuration
     */
    private static void validateSender(SmsChannelProperties properties) {
        String combineKey = properties.getApiKey();
        Assert.notEmpty(combineKey, "apiKey Can't be empty");
        String[] keys = combineKey.trim().split(" ");
        Assert.isTrue(keys.length == 2, "Huawei Cloud SMS apiKey ConfigurationFormatwrongerror，pleaseConfiguration for[accessKeyId sender]");
    }

    private String getAccessKey() {
        return StrUtil.subBefore(properties.getApiKey(), " ", true);
    }

    private String getSender() {
        return StrUtil.subAfter(properties.getApiKey(), " ", true);
    }

    @Override
    public SmsSendRespDTO sendSms(Long sendLogId, String mobile, String apiTemplateId,
                                  List<KeyValue<String, Object>> templateParams) throws Throwable {
        StringBuilder requestBody = new StringBuilder();
        appendToBody(requestBody, "from=", getSender());
        appendToBody(requestBody, "&to=", mobile);
        appendToBody(requestBody, "&templateId=", apiTemplateId);
        appendToBody(requestBody, "&templateParas=", JsonUtils.toJsonString(
                convertList(templateParams, kv -> String.valueOf(kv.getValue()))));
        appendToBody(requestBody, "&statusCallback=", properties.getCallbackUrl());
        appendToBody(requestBody, "&extend=", String.valueOf(sendLogId));
        JSONObject response = request("/sms/batchSendSms/v1/", "POST", requestBody.toString());

        // 2. Resolution request
        if (!response.containsKey("result")) { // For example, the key is incorrect
            return new SmsSendRespDTO().setSuccess(false)
                    .setApiCode(response.getStr("code"))
                    .setApiMsg(response.getStr("description"));
        }
        JSONObject sendResult = response.getJSONArray("result").getJSONObject(0);
        return new SmsSendRespDTO().setSuccess(RESPONSE_CODE_SUCCESS.equals(response.getStr("code")))
                .setSerialNo(sendResult.getStr("smsMsgId")).setApiCode(sendResult.getStr("status"));
    }

    /**
     * askHuawei Cloud SMS
     *
     * @see <a href="Authentication and authentication">https://support.huaweicloud.com/api-msgsms/sms_05_0046.html</a>
     * @param uri ask URI
     * @param method ask Method
     * @param requestBody ask Body
     * @return askresult
     */
    private JSONObject request(String uri, String method, String requestBody) {
        // 1.1 ask Header
        TreeMap<String, String> headers = new TreeMap<>();
        headers.put("Content-Type", "application/x-www-form-urlencoded");
        String sdkDate = FastDateFormat.getInstance("yyyyMMdd'T'HHmmss'Z'", TimeZone.getTimeZone("UTC")).format(new Date());
        headers.put("X-Sdk-Date", sdkDate);
        headers.put("host", HOST);

        // 1.2 Build a signature Header
        String canonicalQueryString = ""; // QueryGinsengnumberfornull
        String canonicalHeaders = "content-type:application/x-www-form-urlencoded\n"
                + "host:"+ HOST +"\n" + "x-sdk-date:" + sdkDate + "\n";
        String canonicalRequest = method + "\n" + uri + "\n" + canonicalQueryString + "\n"
                + canonicalHeaders + "\n" + SIGNEDHEADERS + "\n" + sha256Hex(requestBody);
        String stringToSign = "SDK-HMAC-SHA256" + "\n" + sdkDate + "\n" + sha256Hex(canonicalRequest);
        String signature = SecureUtil.hmacSha256(properties.getApiSecret()).digestHex(stringToSign);  // Calculate the signature
        headers.put("Authorization", "SDK-HMAC-SHA256" + " " + "Access=" + getAccessKey()
                + ", " + "SignedHeaders=" + SIGNEDHEADERS + ", " + "Signature=" + signature);

        // 2. hairriseask
        String responseBody = HttpUtils.post(URL, headers, requestBody);
        return JSONUtil.parseObj(responseBody);
    }

    @Override
    public List<SmsReceiveRespDTO> parseSmsReceiveStatus(String requestBody) {
        Map<String, String> params = HttpUtil.decodeParamMap(requestBody, StandardCharsets.UTF_8);
        // Field reference https://support.huaweicloud.com/api-msgsms/sms_05_0003.html
        return ListUtil.of(new SmsReceiveRespDTO()
                .setSuccess("DELIVRD".equals(params.get("status"))) // Whether the reception is successful
                .setErrorCode(params.get("status")) // Status Report Code
                .setErrorMsg(params.get("statusDesc"))
                .setMobile(params.get("to")) // Phone number
                .setReceiveTime(LocalDateTime.ofInstant(Instant.parse(params.get("updateTime")), ZoneId.of("UTC"))) // Status Report Time
                .setSerialNo(params.get("smsMsgId")) // Send serial number
                .setLogId(Long.valueOf(params.get("extend")))); // User Serial Number
    }

    @Override
    public SmsTemplateRespDTO getSmsTemplate(String apiTemplateId) throws Throwable {
        // magnificentforSMS templateQueryandsending a text message，Two different sets key and secret, with Ali、Tencent has a big difference, and the template query here is not yet implemented
        String[] strs = apiTemplateId.split(" ");
        Assert.isTrue(strs.length == 2, "The format is incorrect and needs to be met:apiTemplateId sender");
        return new SmsTemplateRespDTO().setId(apiTemplateId).setContent(null)
                .setAuditStatus(SmsTemplateAuditStatusEnum.SUCCESS.getStatus()).setAuditReason(null);
    }

    private static void appendToBody(StringBuilder body, String key, String value) {
        if (StrUtil.isNotEmpty(value)) {
            body.append(key).append(HttpUtils.encodeUtf8(value));
        }
    }

}