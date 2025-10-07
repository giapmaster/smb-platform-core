package com.giaphd.core.smb.framework.excel.core.function;

import java.util.List;

/** Excel Column Select Function. */
public interface ExcelColumnSelectFunction {

    /**
     * Get function name
     */
    String getName();

    /**
     * Get dropdown options data source
     */
    List<String> getOptions();

}





