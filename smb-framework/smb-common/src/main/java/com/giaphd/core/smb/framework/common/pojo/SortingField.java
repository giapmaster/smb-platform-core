package com.giaphd.core.smb.framework.common.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * Sorting definition describing how a query should be ordered.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SortingField implements Serializable {

    /** Ascending order keyword. */
    public static final String ORDER_ASC = "asc";
    /** Descending order keyword. */
    public static final String ORDER_DESC = "desc";

    /** Column or property to sort by. */
    private String field;
    /** Direction of the sort. */
    private String order;

}

