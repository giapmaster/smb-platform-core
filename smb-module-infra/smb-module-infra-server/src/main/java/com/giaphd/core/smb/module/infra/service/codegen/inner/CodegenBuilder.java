package com.giaphd.core.smb.module.infra.service.codegen.inner;

import cn.hutool.core.map.MapUtil;
import cn.hutool.core.util.ReflectUtil;
import cn.hutool.core.util.StrUtil;
import com.giaphd.core.smb.framework.mybatis.core.dataobject.BaseDO;
import com.giaphd.core.smb.module.infra.convert.codegen.CodegenConvert;
import com.giaphd.core.smb.module.infra.dal.dataobject.codegen.CodegenColumnDO;
import com.giaphd.core.smb.module.infra.dal.dataobject.codegen.CodegenTableDO;
import com.giaphd.core.smb.module.infra.enums.codegen.CodegenColumnHtmlTypeEnum;
import com.giaphd.core.smb.module.infra.enums.codegen.CodegenColumnListConditionEnum;
import com.giaphd.core.smb.module.infra.enums.codegen.CodegenTemplateTypeEnum;
import com.baomidou.mybatisplus.generator.config.po.TableField;
import com.baomidou.mybatisplus.generator.config.po.TableInfo;
import com.google.common.collect.Sets;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.*;

import static cn.hutool.core.text.CharSequenceUtil.*;
import static cn.hutool.core.util.RandomUtil.randomEle;
import static cn.hutool.core.util.RandomUtil.randomInt;

/**
 * Code generator Builder,Responsible:
 * 1. Put the database tables {@link TableInfo} Definition, constructed into {@link CodegenTableDO}
 * 2. Put the columns of the database {@link TableField} Construct definition, build {@link CodegenColumnDO}
 */
@Component
public class CodegenBuilder {

    /**
     * Field name and {@link CodegenColumnListConditionEnum} Default mapping
     * Note how fields match suffixes
     */
    private static final Map<String, CodegenColumnListConditionEnum> COLUMN_LIST_OPERATION_CONDITION_MAPPINGS =
            MapUtil.<String, CodegenColumnListConditionEnum>builder()
                    .put("name", CodegenColumnListConditionEnum.LIKE)
                    .put("time", CodegenColumnListConditionEnum.BETWEEN)
                    .put("date", CodegenColumnListConditionEnum.BETWEEN)
                    .build();

    /**
     * Field name and {@link CodegenColumnHtmlTypeEnum} Default mapping
     * Note how fields match suffixes
     */
    private static final Map<String, CodegenColumnHtmlTypeEnum> COLUMN_HTML_TYPE_MAPPINGS =
            MapUtil.<String, CodegenColumnHtmlTypeEnum>builder()
                    .put("status", CodegenColumnHtmlTypeEnum.RADIO)
                    .put("sex", CodegenColumnHtmlTypeEnum.RADIO)
                    .put("type", CodegenColumnHtmlTypeEnum.SELECT)
                    .put("image", CodegenColumnHtmlTypeEnum.IMAGE_UPLOAD)
                    .put("file", CodegenColumnHtmlTypeEnum.FILE_UPLOAD)
                    .put("content", CodegenColumnHtmlTypeEnum.EDITOR)
                    .put("description", CodegenColumnHtmlTypeEnum.EDITOR)
                    .put("demo", CodegenColumnHtmlTypeEnum.EDITOR)
                    .put("time", CodegenColumnHtmlTypeEnum.DATETIME)
                    .put("date", CodegenColumnHtmlTypeEnum.DATETIME)
                    .build();

    /**
     * Multi-tenant numbered field names
     */
    public static final String TENANT_ID_FIELD = "tenantId";
    /**
     * {@link com.giaphd.core.smb.framework.mybatis.core.dataobject.BaseDO} Fields of
     */
    public static final Set<String> BASE_DO_FIELDS = new HashSet<>();
    /**
     * æ–°å¢žæ“ä½œï¼Œä¸éœ€è¦ä¼ é€’Fields of
     */
    private static final Set<String> CREATE_OPERATION_EXCLUDE_COLUMN = Sets.newHashSet("id");
    /**
     * ä¿®æ”¹æ“ä½œï¼Œä¸éœ€è¦ä¼ é€’Fields of
     */
    private static final Set<String> UPDATE_OPERATION_EXCLUDE_COLUMN = Sets.newHashSet();
    /**
     * åˆ—surfaceæ“ä½œçš„æ¡ä»¶ï¼Œä¸éœ€è¦ä¼ é€’Fields of
     */
    private static final Set<String> LIST_OPERATION_EXCLUDE_COLUMN = Sets.newHashSet("id");
    /**
     * åˆ—surfaceæ“ä½œçš„ç»“æžœï¼Œä¸éœ€è¦è¿”å›žFields of
     */
    private static final Set<String> LIST_OPERATION_RESULT_EXCLUDE_COLUMN = Sets.newHashSet();

    static {
        Arrays.stream(ReflectUtil.getFields(BaseDO.class)).forEach(field -> BASE_DO_FIELDS.add(field.getName()));
        BASE_DO_FIELDS.add(TENANT_ID_FIELD);
        // deal with OPERATION ç›¸å…³Fields of
        CREATE_OPERATION_EXCLUDE_COLUMN.addAll(BASE_DO_FIELDS);
        UPDATE_OPERATION_EXCLUDE_COLUMN.addAll(BASE_DO_FIELDS);
        LIST_OPERATION_EXCLUDE_COLUMN.addAll(BASE_DO_FIELDS);
        LIST_OPERATION_EXCLUDE_COLUMN.remove("createTime"); // Creation time or may need to be passed
        LIST_OPERATION_RESULT_EXCLUDE_COLUMN.addAll(BASE_DO_FIELDS);
        LIST_OPERATION_RESULT_EXCLUDE_COLUMN.remove("createTime"); // The creation time still needs to be returned
    }

    public CodegenTableDO buildTable(TableInfo tableInfo) {
        CodegenTableDO table = CodegenConvert.INSTANCE.convert(tableInfo);
        initTableDefault(table);
        return table;
    }

    /**
     * initialization Table Default fields for tables
     *
     * @param table Table definition
     */
    private void initTableDefault(CodegenTableDO table) {
        // by system_dept Give an exampleã€‚moduleName for systemã€businessName for deptã€className for Dept
        // å¦‚æžœå¸Œæœ›by System å‰ç¼€ï¼Œåˆ™å¯byæ‰‹åŠ¨åœ¨ã€Code generation - Modify the generation configuration - Basic informationã€‘ï¼Œå°†å®žä½“ç±»åç§°æ”¹for SystemDept Just
        String tableName = table.getTableName().toLowerCase();
        // first step,_ å‰ç¼€çš„å‰é¢ï¼Œä½œfor module Name; step 2,moduleName Must be lowercase;
        table.setModuleName(subBefore(tableName, '_', false).toLowerCase());
        // first step,ç¬¬ä¸€ä¸ª _ å‰ç¼€çš„åŽé¢ï¼Œä½œfor module name; The second step is that there may be multiple _ The situation is converted to a camel; Step 3,businessName Must be lowercase;
        table.setBusinessName(toCamelCase(subAfter(tableName, '_', false)).toLowerCase());
        // hump + é¦–å­—æ¯å¤§å†™ï¼›first step,ç¬¬ä¸€ä¸ª _ å‰ç¼€çš„åŽé¢ï¼Œä½œfor class Name; step 2,humpå‘½å
        table.setClassName(upperFirst(toCamelCase(subAfter(tableName, '_', false))));
        // åŽ»é™¤ç»“å°¾çš„surfaceï¼Œä½œforç±»æè¿°
        table.setClassComment(StrUtil.removeSuffixIgnoreCase(table.getTableComment(), "surface"));
        table.setTemplateType(CodegenTemplateTypeEnum.ONE.getType());
    }

    public List<CodegenColumnDO> buildColumns(Long tableId, List<TableField> tableFields) {
        List<CodegenColumnDO> columns = CodegenConvert.INSTANCE.convertList(tableFields);
        int index = 1;
        for (CodegenColumnDO column : columns) {
            column.setTableId(tableId);
            column.setOrdinalPosition(index++);
            // ç‰¹æ®Šdeal withï¼šByte => Integer
            if (Byte.class.getSimpleName().equals(column.getJavaType())) {
                column.setJavaType(Integer.class.getSimpleName());
            }
            // initialization Column Default fields for columns
            processColumnOperation(column); // deal with CRUD ç›¸å…³Fields ofçš„é»˜è®¤å€¼
            processColumnUI(column); // deal with UI ç›¸å…³Fields ofçš„é»˜è®¤å€¼
            processColumnExample(column); // deal withFieldsçš„ swagger example Example
        }
        return columns;
    }

    private void processColumnOperation(CodegenColumnDO column) {
        // deal with createOperation Fields
        column.setCreateOperation(!CREATE_OPERATION_EXCLUDE_COLUMN.contains(column.getJavaField())
                && !column.getPrimaryKey()); // For primary keys, no need to pass when creating
        // deal with updateOperation Fields
        column.setUpdateOperation(!UPDATE_OPERATION_EXCLUDE_COLUMN.contains(column.getJavaField())
                || column.getPrimaryKey()); // For primary keys, it needs to be passed when updating
        // deal with listOperation Fields
        column.setListOperation(!LIST_OPERATION_EXCLUDE_COLUMN.contains(column.getJavaField())
                && !column.getPrimaryKey()); // å¯¹äºŽä¸»é”®ï¼Œåˆ—surfaceè¿‡æ»¤ä¸éœ€è¦ä¼ é€’
        // deal with listOperationCondition Fields
        COLUMN_LIST_OPERATION_CONDITION_MAPPINGS.entrySet().stream()
                .filter(entry -> StrUtil.endWithIgnoreCase(column.getJavaField(), entry.getKey()))
                .findFirst().ifPresent(entry -> column.setListOperationCondition(entry.getValue().getCondition()));
        if (column.getListOperationCondition() == null) {
            column.setListOperationCondition(CodegenColumnListConditionEnum.EQ.getCondition());
        }
        // deal with listOperationResult Fields
        column.setListOperationResult(!LIST_OPERATION_RESULT_EXCLUDE_COLUMN.contains(column.getJavaField()));
    }

    private void processColumnUI(CodegenColumnDO column) {
        // Match based on suffix
        COLUMN_HTML_TYPE_MAPPINGS.entrySet().stream()
                .filter(entry -> StrUtil.endWithIgnoreCase(column.getJavaField(), entry.getKey()))
                .findFirst().ifPresent(entry -> column.setHtmlType(entry.getValue().getType()));
        // in the case of Boolean typeæ—¶ï¼Œè®¾ç½®for radio type.
        if (Boolean.class.getSimpleName().equals(column.getJavaType())) {
            column.setHtmlType(CodegenColumnHtmlTypeEnum.RADIO.getType());
        }
        // in the case of LocalDateTime typeï¼Œåˆ™è®¾ç½®for datetime type
        if (LocalDateTime.class.getSimpleName().equals(column.getJavaType())) {
            column.setHtmlType(CodegenColumnHtmlTypeEnum.DATETIME.getType());
        }
        // å…œåº•ï¼Œè®¾ç½®é»˜è®¤for input type
        if (column.getHtmlType() == null) {
            column.setHtmlType(CodegenColumnHtmlTypeEnum.INPUT.getType());
        }
    }

    /**
     * deal withFieldsçš„ swagger example Example
     *
     * @param column Fields
     */
    private void processColumnExample(CodegenColumnDO column) {
        // idã€priceã€count etc. may be suffixes of integers
        if (StrUtil.endWithAnyIgnoreCase(column.getJavaField(), "id", "price", "count")) {
            column.setExample(String.valueOf(randomInt(1, Short.MAX_VALUE)));
            return;
        }
        // name
        if (StrUtil.endWithIgnoreCase(column.getJavaField(), "name")) {
            column.setExample(randomEle(new String[]{"Zhang San", "Li Si", "Wang Wu", "Zhao Liu", "taro"}));
            return;
        }
        // status
        if (StrUtil.endWithAnyIgnoreCase(column.getJavaField(), "status", "type")) {
            column.setExample(randomEle(new String[]{"1", "2"}));
            return;
        }
        // url
        if (StrUtil.endWithIgnoreCase(column.getColumnName(), "url")) {
            column.setExample("https://www.iocoder.cn");
            return;
        }
        // reason
        if (StrUtil.endWithIgnoreCase(column.getColumnName(), "reason")) {
            column.setExample(randomEle(new String[]{"dislike", "wrong", "not good", "Not delicious"}));
            return;
        }
        // descriptionã€memoã€remark
        if (StrUtil.endWithAnyIgnoreCase(column.getColumnName(), "description", "memo", "remark")) {
            column.setExample(randomEle(new String[]{"you guess", "casual", "You're right"}));
        }
    }

}

