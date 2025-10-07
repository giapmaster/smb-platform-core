package com.giaphd.core.smb.module.system.service.notify;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.module.system.controller.admin.notify.vo.message.NotifyMessageMyPageReqVO;
import com.giaphd.core.smb.module.system.controller.admin.notify.vo.message.NotifyMessagePageReqVO;
import com.giaphd.core.smb.module.system.dal.dataobject.notify.NotifyMessageDO;
import com.giaphd.core.smb.module.system.dal.dataobject.notify.NotifyTemplateDO;

/**
 * Site message Service interface
 *
 * @author xrcoder
 */
public interface NotifyMessageService {

    /**
     * createSite message
     *
     * @param userId User number
     * @param userType User Type
     * @param template Template information
     * @param templateContent Template content
     * @param templateParams Template parameters
     * @return Site messageserial number
     */
    Long createNotifyMessage(Long userId, Integer userType,
                             NotifyTemplateDO template, String templateContent, Map<String, Object> templateParams);

    /**
     * getSite messagePagination
     *
     * @param pageReqVO Pagination query
     * @return Site messagePagination
     */
    PageResult<NotifyMessageDO> getNotifyMessagePage(NotifyMessagePageReqVO pageReqVO);

    /**
     * get【mine】Site messagePagination
     *
     * @param pageReqVO Pagination query
     * @param userId User number
     * @param userType User Type
     * @return Site messagePagination
     */
    PageResult<NotifyMessageDO> getMyMyNotifyMessagePage(NotifyMessageMyPageReqVO pageReqVO, Long userId, Integer userType);

    /**
     * getSite message
     *
     * @param id serial number
     * @return Site message
     */
    NotifyMessageDO getNotifyMessage(Long id);

    /**
     * get【mine】not yetreadSite messageList
     *
     * @param userId   User number
     * @param userType User Type
     * @param size     quantity
     * @return Site messageList
     */
    List<NotifyMessageDO> getUnreadNotifyMessageList(Long userId, Integer userType, Integer size);

    /**
     * Integritycountusernot yetreadSite messagestripnumber
     *
     * @param userId   User number
     * @param userType User Type
     * @return returnnot yetreadSite messagestripnumber
     */
    Long getUnreadNotifyMessageCount(Long userId, Integer userType);

    /**
     * StandardrememberSite messageforalreadyread
     *
     * @param ids    Site messageserial numbergather
     * @param userId User number
     * @param userType User Type
     * @return Number of updated items
     */
    int updateNotifyMessageRead(Collection<Long> ids, Long userId, Integer userType);

    /**
     * StandardrememberPlacehaveSite messageforalreadyread
     *
     * @param userId   User number
     * @param userType User Type
     * @return Number of updated items
     */
    int updateAllNotifyMessageRead(Long userId, Integer userType);

}
