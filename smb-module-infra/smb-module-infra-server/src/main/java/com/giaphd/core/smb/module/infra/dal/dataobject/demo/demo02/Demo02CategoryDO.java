package com.giaphd.core.smb.module.infra.dal.dataobject.demo.demo02;

import com.giaphd.core.smb.framework.mybatis.core.dataobject.BaseDO;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.*;

/**
 * Example classification DO
 *
 * @author Taro path source code
 */
@TableName("yudao_demo02_category")
@KeySequence("yudao_demo02_category_seq") // For Oracle、PostgreSQL、Kingbase、DB2、H2 The primary key of the database is increased。in the case of MySQL Wait for the database, don't write it。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Demo02CategoryDO extends BaseDO {

    public static final Long PARENT_ID_ROOT = 0L;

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
     * Parentserial number
     */
    private Long parentId;

}