package com.giaphd.core.smb.module.infra.dal.dataobject.demo.demo01;

import com.giaphd.core.smb.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

import java.time.LocalDateTime;

/**
 * Sample Contact DO
 *
 * @author Taro path source code
 */
@TableName("yudao_demo01_contact")
@KeySequence("yudao_demo01_contact_seq") // For Oracle、PostgreSQL、Kingbase、DB2、H2 The primary key of the database is increased。in the case of MySQL Wait for the database, don't write it。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Demo01ContactDO extends BaseDO {

    /**
     * serial number
     */
    @TableId
    private Long id;
    /**
     * name
     */
    private String name;
    /**
     * gender
     *
     * enumerate {@link TODO system_user_sex Corresponding class}
     */
    private Integer sex;
    /**
     * Year of birth
     */
    private LocalDateTime birthday;
    /**
     * Introduction
     */
    private String description;
    /**
     * avatar
     */
    private String avatar;

}