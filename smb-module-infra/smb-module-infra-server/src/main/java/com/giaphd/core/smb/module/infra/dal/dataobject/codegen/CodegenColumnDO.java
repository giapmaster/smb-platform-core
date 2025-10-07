package com.giaphd.core.smb.module.infra.dal.dataobject.codegen;

import com.giaphd.core.smb.framework.mybatis.core.dataobject.BaseDO;
import com.giaphd.core.smb.framework.tenant.core.aop.TenantIgnore;
import com.giaphd.core.smb.module.infra.enums.codegen.CodegenColumnHtmlTypeEnum;
import com.giaphd.core.smb.module.infra.enums.codegen.CodegenColumnListConditionEnum;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.generator.config.po.TableField;
import lombok.Data;

/**
 * Code generation column Field definition
 *
 * @author Taro path source code
 */
@TableName(value = "infra_codegen_column", autoResultMap = true)
@KeySequence("infra_codegen_column_seq") // For Oracle、PostgreSQL、Kingbase、DB2、H2 The primary key of the database is increased。in the case of MySQL Wait for the database, don't write it。
@Data
@TenantIgnore
public class CodegenColumnDO extends BaseDO {

    /**
     * ID serial number
     */
    @TableId
    private Long id;
    /**
     * surfaceserial number
     * <p>
     * Related {@link CodegenTableDO#getId()}
     */
    private Long tableId;

    // ========== Table related fields ==========

    /**
     * Field name
     *
     * Related {@link TableField#getName()}
     */
    private String columnName;
    /**
     * Database field type
     *
     * Related {@link TableField.MetaInfo#getJdbcType()}
     */
    private String dataType;
    /**
     * Field Description
     *
     * Related {@link TableField#getComment()}
     */
    private String columnComment;
    /**
     * Whether to allow empty
     *
     * Related {@link TableField.MetaInfo#isNullable()}
     */
    private Boolean nullable;
    /**
     * Whether the primary key
     *
     * Related {@link TableField#isKeyFlag()}
     */
    private Boolean primaryKey;
    /**
     * Sort
     */
    private Integer ordinalPosition;

    // ========== Java Related fields ==========

    /**
     * Java Attribute Type
     *
     * For example String、Boolean etc.
     *
     * Related {@link TableField#getColumnType()}
     */
    private String javaType;
    /**
     * Java Attribute name
     *
     * Related {@link TableField#getPropertyName()}
     */
    private String javaField;
    /**
     * Dictionary Type
     * <p>
     * Related DictTypeDO of type property
     */
    private String dictType;
    /**
     * Data examples, mainForgenerate Swagger annotationof example Fields
     */
    private String example;

    // ========== CRUD Related fields ==========

    /**
     * Whether Create Create an operationofFields
     */
    private Boolean createOperation;
    /**
     * Whether Update Update operationofFields
     */
    private Boolean updateOperation;
    /**
     * Whether List Query operationofFields
     */
    private Boolean listOperation;
    /**
     * List Query operationofCondition Type
     * <p>
     * enumerate {@link CodegenColumnListConditionEnum}
     */
    private String listOperationCondition;
    /**
     * Whether List Query operationofreturnFields
     */
    private Boolean listOperationResult;

    // ========== UI Related fields ==========

    /**
     * Display Type
     * <p>
     * enumerate {@link CodegenColumnHtmlTypeEnum}
     */
    private String htmlType;

}
