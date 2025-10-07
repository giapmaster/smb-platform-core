package com.giaphd.core.smb.module.system.service.social;

import java.util.List;

import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.module.system.api.social.dto.SocialWxQrcodeReqDTO;
import com.giaphd.core.smb.module.system.api.social.dto.SocialWxaOrderNotifyConfirmReceiveReqDTO;
import com.giaphd.core.smb.module.system.api.social.dto.SocialWxaOrderUploadShippingInfoReqDTO;
import com.giaphd.core.smb.module.system.api.social.dto.SocialWxaSubscribeMessageSendReqDTO;
import com.giaphd.core.smb.module.system.controller.admin.socail.vo.client.SocialClientPageReqVO;
import com.giaphd.core.smb.module.system.controller.admin.socail.vo.client.SocialClientSaveReqVO;
import com.giaphd.core.smb.module.system.dal.dataobject.social.SocialClientDO;
import com.giaphd.core.smb.module.system.enums.social.SocialTypeEnum;

import cn.binarywang.wx.miniapp.bean.WxMaPhoneNumberInfo;
import jakarta.validation.Valid;
import me.chanjar.weixin.common.bean.WxJsapiSignature;
import me.chanjar.weixin.common.bean.subscribemsg.TemplateInfo;
import me.zhyd.oauth.model.AuthUser;

/**
 * Social apps Service interface
 *
 * @author Taro path source code
 */
public interface SocialClientService {

    /**
     * Obtain the authorization of social platforms URL
     *
     * @param socialType  Types of social platforms {@link SocialTypeEnum}
     * @param userType    User Type
     * @param redirectUri Redirect URL
     * @return Authorization of social platforms URL
     */
    String getAuthorizeUrl(Integer socialType, Integer userType, String redirectUri);

    /**
     * Request a social platform, authorized users
     *
     * @param socialType Types of social platforms
     * @param userType   User Type
     * @param code       Authorization code
     * @param state      Authorization state
     * @return AuthorizationUsers
     */
    AuthUser getAuthUser(Integer socialType, Integer userType, String code, String state);

    // =================== Unique to WeChat public account ===================

    /**
     * Create a WeChat official account JS SDK Initialize the required signature
     *
     * @param userType User Type
     * @param url      Visited URL address
     * @return sign
     */
    WxJsapiSignature createWxMpJsapiSignature(Integer userType, String url);

    // =================== Unique to WeChat Mini Program ===================

    /**
     * Obtain mobile information of WeChat applets
     *
     * @param userType  User Type
     * @param phoneCode handmachineAuthorization code
     * @return Mobile phone information
     */
    WxMaPhoneNumberInfo getWxMaPhoneNumberInfo(Integer userType, String phoneCode);

    /**
     * Obtain the QR code of the applet
     *
     * @param reqVO Request information
     * @return Mini Program QR Code
     */
    byte[] getWxaQrcode(SocialWxQrcodeReqDTO reqVO);

    /**
     * Get WeChat Xiaocheng subscription template
     *
     * The purpose of caching: Considering that WeChat applet subscribes to messages and will hardly change after selecting a template, caching increases query efficiency
     *
     * @param userType User Type
     * @return WeChat Xiaocheng Subscription Template
     */
    List<TemplateInfo> getSubscribeTemplateList(Integer userType);

    /**
     * Send WeChat applet subscription message
     *
     * @param reqDTO     ask
     * @param templateId Template number
     * @param openId     member openId
     */
    void sendSubscribeMessage(SocialWxaSubscribeMessageSendReqDTO reqDTO, String templateId, String openId);

    /**
     * Upload orders and ship them to WeChat applet
     *
     * @param userType User Type
     * @param reqDTO ask
     */
    void uploadWxaOrderShippingInfo(Integer userType, SocialWxaOrderUploadShippingInfoReqDTO reqDTO);

    /**
     * Notify orders to be received to WeChat applet
     *
     * @param userType User Type
     * @param reqDTO ask
     */
    void notifyWxaOrderConfirmReceive(Integer userType, SocialWxaOrderNotifyConfirmReceiveReqDTO reqDTO);

    // =================== Client Management ===================

    /**
     * Create a social client
     *
     * @param createReqVO Create information
     * @return serial number
     */
    Long createSocialClient(@Valid SocialClientSaveReqVO createReqVO);

    /**
     * Update social client
     *
     * @param updateReqVO Update information
     */
    void updateSocialClient(@Valid SocialClientSaveReqVO updateReqVO);

    /**
     * Delete social clients
     *
     * @param id serial number
     */
    void deleteSocialClient(Long id);

    /**
     * batchDelete social clients
     *
     * @param ids serial numberArray
     */
    void deleteSocialClientList(List<Long> ids);

    /**
     * Get a social client
     *
     * @param id serial number
     * @return Social Client
     */
    SocialClientDO getSocialClient(Long id);

    /**
     * Get a social clientPagination
     *
     * @param pageReqVO Pagination query
     * @return Social ClientPagination
     */
    PageResult<SocialClientDO> getSocialClientPage(SocialClientPageReqVO pageReqVO);

}
