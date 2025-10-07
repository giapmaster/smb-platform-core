package com.giaphd.core.smb.module.system.service.notice;

import static com.giaphd.core.smb.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.giaphd.core.smb.module.system.enums.ErrorCodeConstants.NOTICE_NOT_FOUND;

import java.util.List;

import org.springframework.stereotype.Service;

import com.giaphd.core.smb.framework.common.pojo.PageResult;
import com.giaphd.core.smb.framework.common.util.object.BeanUtils;
import com.giaphd.core.smb.module.system.controller.admin.notice.vo.NoticePageReqVO;
import com.giaphd.core.smb.module.system.controller.admin.notice.vo.NoticeSaveReqVO;
import com.giaphd.core.smb.module.system.dal.dataobject.notice.NoticeDO;
import com.giaphd.core.smb.module.system.dal.mysql.notice.NoticeMapper;
import com.google.common.annotations.VisibleForTesting;

import jakarta.annotation.Resource;

/**
 * Notices and Announcements Service Implementation Class
 *
 * @author Taro path source code
 */
@Service
public class NoticeServiceImpl implements NoticeService {

    @Resource
    private NoticeMapper noticeMapper;

    @Override
    public Long createNotice(NoticeSaveReqVO createReqVO) {
        NoticeDO notice = BeanUtils.toBean(createReqVO, NoticeDO.class);
        noticeMapper.insert(notice);
        return notice.getId();
    }

    @Override
    public void updateNotice(NoticeSaveReqVO updateReqVO) {
        // Verify whether it exists
        validateNoticeExists(updateReqVO.getId());
        // renewNotices and Announcements
        NoticeDO updateObj = BeanUtils.toBean(updateReqVO, NoticeDO.class);
        noticeMapper.updateById(updateObj);
    }

    @Override
    public void deleteNotice(Long id) {
        // Verify whether it exists
        validateNoticeExists(id);
        // deleteNotices and Announcements
        noticeMapper.deleteById(id);
    }

    @Override
    public void deleteNoticeList(List<Long> ids) {
        noticeMapper.deleteByIds(ids);
    }

    @Override
    public PageResult<NoticeDO> getNoticePage(NoticePageReqVO reqVO) {
        return noticeMapper.selectPage(reqVO);
    }

    @Override
    public NoticeDO getNotice(Long id) {
        return noticeMapper.selectById(id);
    }

    @VisibleForTesting
    public void validateNoticeExists(Long id) {
        if (id == null) {
            return;
        }
        NoticeDO notice = noticeMapper.selectById(id);
        if (notice == null) {
            throw exception(NOTICE_NOT_FOUND);
        }
    }

}
