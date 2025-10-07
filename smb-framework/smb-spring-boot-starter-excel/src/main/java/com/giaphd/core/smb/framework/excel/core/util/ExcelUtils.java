package com.giaphd.core.smb.framework.excel.core.util;

import java.io.IOException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.giaphd.core.smb.framework.common.util.http.HttpUtils;
import com.giaphd.core.smb.framework.excel.core.handler.ColumnWidthMatchStyleStrategy;
import com.giaphd.core.smb.framework.excel.core.handler.SelectSheetWriteHandler;

import cn.idev.excel.FastExcelFactory;
import cn.idev.excel.converters.longconverter.LongStringConverter;
import jakarta.servlet.http.HttpServletResponse;


/**
 * Excel utility class
 *
 */
public class ExcelUtils {

    /**
     * Write list data as Excel response to frontend
     *
     * @param response Response object
     * @param filename Filename
     * @param sheetName Excel sheet name
     * @param head Excel header class
     * @param data List of data
     * @param <T> Generic type to ensure consistency between head and data
     * @throws IOException If write fails
     */
    public static <T> void write(HttpServletResponse response, String filename, String sheetName,
                                 Class<T> head, List<T> data) throws IOException {
        
        FastExcelFactory.write(response.getOutputStream(), head)
                .autoCloseStream(false) // Don't close the output stream automatically
                .registerWriteHandler(new ColumnWidthMatchStyleStrategy()) // Custom column width
                .registerWriteHandler(new SelectSheetWriteHandler(head)) // Support drop-down list
                .registerConverter(new LongStringConverter()) // Long to string converter to avoid loss of precision
                .sheet(sheetName).doWrite(data);
        
        response.addHeader("Content-Disposition", "attachment;filename=" + HttpUtils.encodeUtf8(filename));
        response.setContentType("application/vnd.ms-excel;charset=UTF-8");
    }

    /**
     * Read Excel file into list of objects
     *
     * @param file Excel file
     * @param head Class of target object
     * @return List of parsed objects
     * @throws IOException If read fails
     */
    public static <T> List<T> read(MultipartFile file, Class<T> head) throws IOException {
        return FastExcelFactory.read(file.getInputStream(), head, null)
                .autoCloseStream(false)  // Don't close the input stream automatically
                .doReadAllSync();
    }

}





