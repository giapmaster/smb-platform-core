package com.giaphd.core.smb.module.system.api.social;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.cloud.openfeign.SpringQueryMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.giaphd.core.smb.framework.common.pojo.CommonResult;
import com.giaphd.core.smb.module.system.api.social.dto.SocialWxJsapiSignatureRespDTO;
import com.giaphd.core.smb.module.system.api.social.dto.SocialWxPhoneNumberInfoRespDTO;
import com.giaphd.core.smb.module.system.api.social.dto.SocialWxQrcodeReqDTO;
import com.giaphd.core.smb.module.system.api.social.dto.SocialWxaOrderNotifyConfirmReceiveReqDTO;
import com.giaphd.core.smb.module.system.api.social.dto.SocialWxaOrderUploadShippingInfoReqDTO;
import com.giaphd.core.smb.module.system.api.social.dto.SocialWxaSubscribeMessageSendReqDTO;
import com.giaphd.core.smb.module.system.api.social.dto.SocialWxaSubscribeTemplateRespDTO;
import com.giaphd.core.smb.module.system.enums.ApiConstants;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@FeignClient(name = ApiConstants.NAME) // TODO taro:fallbackFactory =
@Tag(name = "RPC Serve - Social apps")
public interface SocialClientApi {

    String PREFIX = ApiConstants.PREFIX + "/social-client";

    @GetMapping(PREFIX + "/get-authorize-url")
    @Operation(summary = "Obtain the authorization of social platforms URL")
    @Parameters({
            @Parameter(name = "socialType", description = "Types of social platforms", example = "1", required = true),
            @Parameter(name = "userType", description = "User Type", example = "1", required = true),
            @Parameter(name = "redirectUri", description = "Redirect URL", example = "https://www.iocoder.cn", required = true)
    })
    CommonResult<String> getAuthorizeUrl(@RequestParam("socialType") Integer socialType,
                                         @RequestParam("userType") Integer userType,
                                         @RequestParam("redirectUri") String redirectUri);

    @GetMapping(PREFIX + "/create-wx-mp-jsapi-signature")
    @Operation(summary = "Create a WeChat public account JS SDK Initialize the required signature")
    @Parameters({
            @Parameter(name = "userType", description = "User Type", example = "1", required = true),
            @Parameter(name = "url", description = "access URL", example = "https://www.iocoder.cn", required = true)
    })
    CommonResult<SocialWxJsapiSignatureRespDTO> createWxMpJsapiSignature(@RequestParam("userType") Integer userType,
                                                                         @RequestParam("url") String url);

    @GetMapping(PREFIX + "/create-wx-ma-phone-number-info")
    @Operation(summary = "Obtain mobile information of WeChat applets")
    @Parameters({
            @Parameter(name = "userType", description = "User Type", example = "1", required = true),
            @Parameter(name = "phoneCode", description = "Mobile phone authorization code", example = "yudao11", required = true)
    })
    CommonResult<SocialWxPhoneNumberInfoRespDTO> getWxMaPhoneNumberInfo(@RequestParam("userType") Integer userType,
                                                                        @RequestParam("phoneCode") String phoneCode);

    @GetMapping(PREFIX + "/get-wxa-qrcode")
    @Operation(summary = "Obtain the QR code of the applet")
    CommonResult<byte[]> getWxaQrcode(@SpringQueryMap SocialWxQrcodeReqDTO reqVO);

    @GetMapping(PREFIX + "/get-wxa-subscribe-template-list")
    @Operation(summary = "Get WeChat Xiaocheng subscription template")
    CommonResult<List<SocialWxaSubscribeTemplateRespDTO>> getWxaSubscribeTemplateList(@RequestParam("userType") Integer userType);

    @PostMapping(PREFIX + "/send-wxa-subscribe-message")
    @Operation(summary = "Send WeChat applet subscription message")
    CommonResult<Boolean> sendWxaSubscribeMessage(@Valid @RequestBody SocialWxaSubscribeMessageSendReqDTO reqDTO);

    /**
     * Upload orders and ship them to WeChat applet
     *
     * @param userType User Type
     * @param reqDTO ask
     */
    @PostMapping(PREFIX + "/upload-wxa-order-shipping-info")
    @Operation(summary = "Upload orders and ship them to WeChat applet")
    CommonResult<Boolean> uploadWxaOrderShippingInfo(@RequestParam("userType") Integer userType,
                                                     @Valid @RequestBody SocialWxaOrderUploadShippingInfoReqDTO reqDTO);

    @PostMapping(PREFIX + "/notify-wxa-order-confirm-receive")
    @Operation(summary = "Notify orders to be received to WeChat applet")
    CommonResult<Boolean>  notifyWxaOrderConfirmReceive(@RequestParam("userType") Integer userType,
                                                        @Valid @RequestBody SocialWxaOrderNotifyConfirmReceiveReqDTO reqDTO);

}
