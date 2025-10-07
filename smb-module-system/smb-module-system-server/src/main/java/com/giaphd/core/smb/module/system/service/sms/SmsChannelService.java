package com.giaphd.core.smb.module.system.service.sms;

import java.util.List;

import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.module.system.controller.admin.sms.vo.channel.SmsChannelPageReqVO;
import com.giaphd.core.smb.module.system.controller.admin.sms.vo.channel.SmsChannelSaveReqVO;
import com.giaphd.core.smb.module.system.dal.dataobject.sms.SmsChannelDO;
import com.giaphd.core.smb.module.system.framework.sms.core.client.SmsClient;

import jakarta.validation.Valid;

/**
 * SMS channel Service interface
 *
 * @author zzf
 * @since 2021/1/25 9:24
 */
public interface SmsChannelService {

    /**
     * createSMS channel
     *
     * @param createReqVO Create information
     * @return serial number
     */
    Long createSmsChannel(@Valid SmsChannelSaveReqVO createReqVO);

    /**
     * renewSMS channel
     *
     * @param updateReqVO Update information
     */
    void updateSmsChannel(@Valid SmsChannelSaveReqVO updateReqVO);

    /**
     * deleteSMS channel
     *
     * @param id serial number
     */
    void deleteSmsChannel(Long id);

    /**
     * Batch DeleteSMS channel
     *
     * @param ids serial numberArray
     */
    void deleteSmsChannelList(List<Long> ids);

    /**
     * getSMS channel
     *
     * @param id serial number
     * @return SMS channel
     */
    SmsChannelDO getSmsChannel(Long id);

    /**
     * getPlacehaveSMS channelList
     *
     * @return SMS channelList
     */
    List<SmsChannelDO> getSmsChannelList();

    /**
     * getSMS channelPagination
     *
     * @param pageReqVO Pagination query
     * @return SMS channelPagination
     */
    PageResult<SmsChannelDO> getSmsChannelPage(SmsChannelPageReqVO pageReqVO);

    /**
     * Get a SMS client
     *
     * @param id serial number
     * @return SMS client
     */
    SmsClient getSmsClient(Long id);

    /**
     * Get a SMS client
     *
     * @param code coding
     * @return SMS client
     */
    SmsClient getSmsClient(String code);

}
