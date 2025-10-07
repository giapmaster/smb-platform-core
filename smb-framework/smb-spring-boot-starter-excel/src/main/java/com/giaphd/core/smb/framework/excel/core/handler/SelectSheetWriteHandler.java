package com.giaphd.core.smb.framework.excel.core.handler;

import static com.giaphd.core.smb.framework.common.util.collection.CollectionUtils.convertList;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.hssf.usermodel.HSSFDataValidation;
import org.apache.poi.ss.usermodel.DataValidation;
import org.apache.poi.ss.usermodel.DataValidationConstraint;
import org.apache.poi.ss.usermodel.DataValidationHelper;
import org.apache.poi.ss.usermodel.Name;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddressList;

import com.giaphd.core.smb.framework.common.core.KeyValue;
import com.giaphd.core.smb.framework.dict.core.DictFrameworkUtils;
import com.giaphd.core.smb.framework.excel.core.annotations.ExcelColumnSelect;
import com.giaphd.core.smb.framework.excel.core.function.ExcelColumnSelectFunction;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.lang.Assert;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.extra.spring.SpringUtil;
import cn.hutool.poi.excel.ExcelUtil;
import cn.idev.excel.annotation.ExcelIgnore;
import cn.idev.excel.annotation.ExcelIgnoreUnannotated;
import cn.idev.excel.annotation.ExcelProperty;
import cn.idev.excel.write.handler.SheetWriteHandler;
import cn.idev.excel.write.metadata.holder.WriteSheetHolder;
import cn.idev.excel.write.metadata.holder.WriteWorkbookHolder;
import lombok.extern.slf4j.Slf4j;


/**
 * Implements dropdown box based on fixed sheet
 *
 */
@Slf4j
public class SelectSheetWriteHandler implements SheetWriteHandler {

    /**
     * First row number for dropdown validation
     */
    public static final int FIRST_ROW = 1;

    /**
     * Last row number for dropdown validation
     */
    public static final int LAST_ROW = 2000;

    /**
     * Name of the dictionary sheet
     */
    private static final String DICT_SHEET_NAME = "Dictionary";

    /**
     * Map to store select dropdown data for each column
     * Key: Column index
     * Value: List of dropdown options
     */
    private final Map<Integer, List<String>> selectMap = new HashMap<>();

    /**
     * Constructor that parses dropdown data from header class
     *
     * @param head Header class with annotations
     */
    public SelectSheetWriteHandler(Class<?> head) {
        
        int colIndex = 0;
        boolean ignoreUnannotated = head.isAnnotationPresent(ExcelIgnoreUnannotated.class);
        for (Field field : head.getDeclaredFields()) {
            
            
            if (isStaticFinalOrTransient(field) ) {
                continue;
            }
            
            if ((ignoreUnannotated && !field.isAnnotationPresent(ExcelProperty.class))
                    || field.isAnnotationPresent(ExcelIgnore.class)) {
                continue;
            }

            
            if (field.isAnnotationPresent(ExcelColumnSelect.class)) {
                ExcelProperty excelProperty = field.getAnnotation(ExcelProperty.class);
                if (excelProperty != null && excelProperty.index() != -1) {
                    colIndex = excelProperty.index();
                }
                getSelectDataList(colIndex, field);
            }
            colIndex++;
        }
    }

    /**
     * Check if a field is static final or transient
     * Note: FastExcel ignores static final and transient fields by default
     * 
     * @param field Field to check
     * @return True if the field is static final or transient
     */
    private boolean isStaticFinalOrTransient(Field field) {
        return (Modifier.isStatic(field.getModifiers()) && Modifier.isFinal(field.getModifiers()))
                || Modifier.isTransient(field.getModifiers());
    }


    /**
     * Get dropdown select data list and add it to selectMap
     * This handles fields annotated with @ExcelColumnSelect
     *
     * @param colIndex Column index
     * @param field Field to process
     */
    private void getSelectDataList(int colIndex, Field field) {
        ExcelColumnSelect columnSelect = field.getAnnotation(ExcelColumnSelect.class);
        String dictType = columnSelect.dictType();
        String functionName = columnSelect.functionName();
        Assert.isTrue(ObjectUtil.isNotEmpty(dictType) || ObjectUtil.isNotEmpty(functionName),
        "Field({}) @ExcelColumnSelect annotation, dictType and functionName cannot both be empty", field.getName());

        
        if (StrUtil.isNotEmpty(dictType)) { 
            selectMap.put(colIndex, DictFrameworkUtils.getDictDataLabelList(dictType));
            return;
        }

        
        Map<String, ExcelColumnSelectFunction> functionMap = SpringUtil.getApplicationContext().getBeansOfType(ExcelColumnSelectFunction.class);
        ExcelColumnSelectFunction function = CollUtil.findOne(functionMap.values(), item -> item.getName().equals(functionName));
        Assert.notNull(function, "Function({}) not found", functionName);
        selectMap.put(colIndex, function.getOptions());
    }

    @Override
    public void afterSheetCreate(WriteWorkbookHolder writeWorkbookHolder, WriteSheetHolder writeSheetHolder) {
        if (CollUtil.isEmpty(selectMap)) {
            return;
        }

        
        DataValidationHelper helper = writeSheetHolder.getSheet().getDataValidationHelper(); 
        Workbook workbook = writeWorkbookHolder.getWorkbook(); 
        List<KeyValue<Integer, List<String>>> keyValues = convertList(selectMap.entrySet(), entry -> new KeyValue<>(entry.getKey(), entry.getValue()));
        keyValues.sort(Comparator.comparing(item -> item.getValue().size())); 

        
        Sheet dictSheet = workbook.createSheet(DICT_SHEET_NAME);
        for (KeyValue<Integer, List<String>> keyValue : keyValues) {
            int rowLength = keyValue.getValue().size();
            
            for (int i = 0; i < rowLength; i++) {
                Row row = dictSheet.getRow(i);
                if (row == null) {
                    row = dictSheet.createRow(i);
                }
                row.createCell(keyValue.getKey()).setCellValue(keyValue.getValue().get(i));
            }
            
            setColumnSelect(writeSheetHolder, workbook, helper, keyValue);
        }
    }

    /** set Column Select method. */
    private static void setColumnSelect(WriteSheetHolder writeSheetHolder, Workbook workbook, DataValidationHelper helper,
                                        KeyValue<Integer, List<String>> keyValue) {
        
        Name name = workbook.createName();
        String excelColumn = ExcelUtil.indexToColName(keyValue.getKey());
        
        String refers = DICT_SHEET_NAME + "!$" + excelColumn + "$1:$" + excelColumn + "$" + keyValue.getValue().size();
        name.setNameName("dict" + keyValue.getKey()); 
        name.setRefersToFormula(refers); 

        
        DataValidationConstraint constraint = helper.createFormulaListConstraint("dict" + keyValue.getKey()); 
        
        CellRangeAddressList rangeAddressList = new CellRangeAddressList(FIRST_ROW, LAST_ROW,
                keyValue.getKey(), keyValue.getKey());
        DataValidation validation = helper.createValidation(constraint, rangeAddressList);
        if (validation instanceof HSSFDataValidation) {
            validation.setSuppressDropDownArrow(false);
        } else {
            validation.setSuppressDropDownArrow(true);
            validation.setShowErrorBox(true);
        }
        
        validation.setErrorStyle(DataValidation.ErrorStyle.STOP);
        validation.createErrorBox("Prompt", "This value does not exist in the dropdown options!");
        
        writeSheetHolder.getSheet().addValidationData(validation);
    }

}




