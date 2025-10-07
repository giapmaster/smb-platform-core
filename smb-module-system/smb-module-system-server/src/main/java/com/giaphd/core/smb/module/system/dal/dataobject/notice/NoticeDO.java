package com.giaphd.core.smb.module.system.dal.dataobject.notice;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableName;
import com.giaphd.core.smb.framework.common.enums.CommonStatusEnum;
import com.giaphd.core.smb.framework.mybatis.core.dataobject.BaseDO;
import com.giaphd.core.smb.module.system.enums.notice.NoticeTypeEnum;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Notice Announcement Form
 *
 * @author ruoyi
 */
@TableName("system_notice")
@KeySequence("system_notice_seq") // For Oracle、PostgreSQL、Kingbase、DB2、H2 The primary key of the database is increased。in the case of MySQL Wait for the database, don't write it。
@Data
@EqualsAndHashCode(callSuper = true)
public class NoticeDO extends BaseDO {

    /**
     * announcementID
     */
    private Long id;
    /**
     * announcementtitle
     */
    private String title;
    /**
     * announcementtype
     *
     * enumerate {@link NoticeTypeEnum}
     */
    private Integer type;
    /**
     * announcementcontent
     */
    private String content;
    /**
     * announcementstate
     *
     * enumerate {@link CommonStatusEnum}
     */
    private Integer status;

}
