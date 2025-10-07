package com.giaphd.core.smb.module.infra.dal.dataobject.codegen;

import com.giaphd.core.smb.framework.mybatis.core.dataobject.BaseDO;
import com.giaphd.core.smb.framework.tenant.core.aop.TenantIgnore;
import com.giaphd.core.smb.module.infra.dal.dataobject.db.DataSourceConfigDO;
import com.giaphd.core.smb.module.infra.enums.codegen.CodegenFrontTypeEnum;
import com.giaphd.core.smb.module.infra.enums.codegen.CodegenSceneEnum;
import com.giaphd.core.smb.module.infra.enums.codegen.CodegenTemplateTypeEnum;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.generator.config.po.TableInfo;
import lombok.Data;

/**
 * Code generation table Table definition
 *
 * @author Taro path source code
 */
@TableName(value = "infra_codegen_table", autoResultMap = true)
@KeySequence("infra_codegen_table_seq") // For Oracleã€PostgreSQLã€Kingbaseã€DB2ã€H2 The primary key of the database is increasedã€‚in the case of MySQL Wait for the database, don't write itã€‚
@Data
@TenantIgnore
public class CodegenTableDO extends BaseDO {

    /**
     * ID serial number
     */
    @TableId
    private Long id;

    /**
     * Data Sourceserial number
     *
     * Related {@link DataSourceConfigDO#getId()}
     */
    private Long dataSourceConfigId;
    /**
     * Generate scene
     *
     * enumerate {@link CodegenSceneEnum}
     */
    private Integer scene;

    // ========== Table related fields ==========

    /**
     * Table name
     *
     * Related {@link TableInfo#getName()}
     */
    private String tableName;
    /**
     * Table description
     *
     * Related {@link TableInfo#getComment()}
     */
    private String tableComment;
    /**
     * Remark
     */
    private String remark;

    // ========== Class-related fields ==========

    /**
     * Module name, i.e. first-level directory
     *
     * For example,systemã€infraã€tool etc.
     */
    private String moduleName;
    /**
     * Business name, i.e. secondary directory
     *
     * For example,userã€permissionã€dict etc.
     */
    private String businessName;
    /**
     * Class name (capital letter)
     *
     * For example,SysUserã€SysMenuã€SysDictData etc.
     */
    private String className;
    /**
     * Class Description
     */
    private String classComment;
    /**
     * author
     */
    private String author;

    // ========== Generate related fields ==========

    /**
     * Template type
     *
     * enumerate {@link CodegenTemplateTypeEnum}
     */
    private Integer templateType;
    /**
     * Code generationofFront-end type
     *
     * enumerate {@link CodegenFrontTypeEnum}
     */
    private Integer frontType;

    // ========== Menu related fields ==========

    /**
     * Parent Menuserial number
     *
     * Related MenuDO of id property
     */
    private Long parentMenuId;

    // ========== masterTable related fields ==========

    /**
     * Main tableofserial number
     *
     * Related {@link CodegenTableDO#getId()}
     */
    private Long masterTableId;
    /**
     * ã€Ownã€‘Sub-tableRelatedMain tableofFieldsserial number
     *
     * Related {@link CodegenColumnDO#getId()}
     */
    private Long subJoinColumnId;
    /**
     * Is the main table and the subtable one-to-many
     *
     * true: One to many
     * false: One to one
     */
    private Boolean subJoinMany;

    // ========== TreeTable related fields ==========

    /**
     * Treeè¡¨ofçˆ¶Fieldsserial number
     *
     * Related {@link CodegenColumnDO#getId()}
     */
    private Long treeParentColumnId;
    /**
     * Treeè¡¨ofnameFieldsserial number
     *
     * nameofPurpose: When added or modified,select Box displayofFields
     *
     * Related {@link CodegenColumnDO#getId()}
     */
    private Long treeNameColumnId;

}

