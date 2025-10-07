package com.giaphd.core.smb.module.system.framework.sms.core.client.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import com.giaphd.core.smb.framework.common.core.KeyValue;
import com.giaphd.core.smb.framework.common.util.collection.MapUtils;
import com.giaphd.core.smb.framework.common.util.json.JsonUtils;
import com.giaphd.core.smb.module.system.framework.sms.core.client.dto.SmsReceiveRespDTO;
import com.giaphd.core.smb.module.system.framework.sms.core.client.dto.SmsSendRespDTO;
import com.giaphd.core.smb.module.system.framework.sms.core.client.dto.SmsTemplateRespDTO;
import com.giaphd.core.smb.module.system.framework.sms.core.enums.SmsTemplateAuditStatusEnum;
import com.giaphd.core.smb.module.system.framework.sms.core.property.SmsChannelProperties;

import cn.hutool.core.codec.Base64;
import cn.hutool.core.lang.Assert;
import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.digest.DigestUtil;
import cn.hutool.crypto.digest.HmacAlgorithm;
import cn.hutool.http.HttpUtil;

/**
 * Based on DingTalk WebHook Implemented debugging SMS client implementation class
 *
 * Considering saving money, we use DingTalk WebHook Simulate SMS for easy debugging。
 *
 * @author Taro path source code
 */
public class DebugDingTalkSmsClient extends AbstractSmsClient {

    public DebugDingTalkSmsClient(SmsChannelProperties properties) {
        super(properties);
        Assert.notEmpty(properties.getApiKey(), "apiKey Can't be empty");
        Assert.notEmpty(properties.getApiSecret(), "apiSecret Can't be empty");
    }

    @Override
    public SmsSendRespDTO sendSms(Long sendLogId, String mobile,
                                  String apiTemplateId, List<KeyValue<String, Object>> templateParams) throws Throwable {
        // Build request
        String url = buildUrl("robot/send");
        Map<String, Object> params = new HashMap<>();
        params.put("msgtype", "text");
        String content = String.format("【Simulation text messages】\nPhone number:%s\nSMS log number:%d\nTemplate parameters:%s",
                mobile, sendLogId, MapUtils.convertMap(templateParams));
        params.put("text", MapUtil.builder().put("content", content).build());
        // Execute a request
        String responseText = HttpUtil.post(url, JsonUtils.toJsonString(params));
        // Analysis results
        Map<?, ?> responseObj = JsonUtils.parseObject(responseText, Map.class);
        String errorCode = MapUtil.getStr(responseObj, "errcode");
        return new SmsSendRespDTO().setSuccess(Objects.equals(errorCode, "0")).setSerialNo(StrUtil.uuid())
                .setApiCode(errorCode).setApiMsg(MapUtil.getStr(responseObj, "errorMsg"));
    }

    /**
     * Build requestaddress
     *
     * See <a href="https://developers.dingtalk.com/document/app/custom-robot-access/title-nfv-794-g71">document</a>
     *
     * @param path Request path
     * @return Request address
     */
    @SuppressWarnings("SameParameterValue")
    private String buildUrl(String path) {
        // generate timestamp
        long timestamp = System.currentTimeMillis();
        // generate sign
        String secret = properties.getApiSecret();
        String stringToSign = timestamp + "\n" + secret;
        byte[] signData = DigestUtil.hmac(HmacAlgorithm.HmacSHA256, StrUtil.bytes(secret)).digest(stringToSign);
        String sign = Base64.encode(signData);
        // Build the final URL
        return String.format("https://oapi.dingtalk.com/%sTreeaccess_token=%s&timestamp=%d&sign=%s",
                path, properties.getApiKey(), timestamp, sign);
    }

    @Override
    public List<SmsReceiveRespDTO> parseSmsReceiveStatus(String text) {
        throw new UnsupportedOperationException("Simulation text messagesClient，No need to parse the callback for the time being");
    }

    @Override
    public SmsTemplateRespDTO getSmsTemplate(String apiTemplateId) {
        return new SmsTemplateRespDTO().setId(apiTemplateId).setContent("")
                .setAuditStatus(SmsTemplateAuditStatusEnum.SUCCESS.getStatus()).setAuditReason("");
    }

}
