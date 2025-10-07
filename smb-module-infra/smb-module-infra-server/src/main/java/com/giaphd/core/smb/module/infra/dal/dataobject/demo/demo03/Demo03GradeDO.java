package com.giaphd.core.smb.module.infra.dal.dataobject.demo.demo03;

import com.giaphd.core.smb.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * Student class DO
 *
 * @author Taro path source code
 */
@TableName("yudao_demo03_grade")
@KeySequence("yudao_demo03_grade_seq") // For Oracle、PostgreSQL、Kingbase、DB2、H2 The primary key of the database is increased。in the case of MySQL Wait for the database, don't write it。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Demo03GradeDO extends BaseDO {

    /**
     * serial number
     */
    @TableId
    private Long id;
    /**
     * studentserial number
     */
    private Long studentId;
    /**
     * name
     */
    private String name;
    /**
     * head teacher
     */
    private String teacher;

}