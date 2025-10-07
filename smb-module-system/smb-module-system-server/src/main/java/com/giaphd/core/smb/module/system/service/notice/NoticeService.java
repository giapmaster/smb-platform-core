package com.giaphd.core.smb.module.system.service.notice;

import java.util.List;

import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.module.system.controller.admin.notice.vo.NoticePageReqVO;
import com.giaphd.core.smb.module.system.controller.admin.notice.vo.NoticeSaveReqVO;
import com.giaphd.core.smb.module.system.dal.dataobject.notice.NoticeDO;

/**
 * Notices and Announcements Service interface
 */
public interface NoticeService {

    /**
     * createNotices and Announcements
     *
     * @param createReqVO Notices and Announcements
     * @return serial number
     */
    Long createNotice(NoticeSaveReqVO createReqVO);

    /**
     * renewNotices and Announcements
     *
     * @param reqVO Notices and Announcements
     */
    void updateNotice(NoticeSaveReqVO reqVO);

    /**
     * deleteNotices and Announcements
     *
     * @param id serial number
     */
    void deleteNotice(Long id);

    /**
     * Batch DeleteNotices and Announcements
     *
     * @param ids serial numberList
     */
    void deleteNoticeList(List<Long> ids);

    /**
     * getNotices and AnnouncementsPagination list
     *
     * @param reqVO Pagination conditions
     * @return Department paging list
     */
    PageResult<NoticeDO> getNoticePage(NoticePageReqVO reqVO);

    /**
     * getNotices and Announcements
     *
     * @param id serial number
     * @return Notices and Announcements
     */
    NoticeDO getNotice(Long id);

}
