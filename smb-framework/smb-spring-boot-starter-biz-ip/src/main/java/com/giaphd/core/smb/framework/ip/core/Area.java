package com.giaphd.core.smb.framework.ip.core;

import com.giaphd.core.smb.framework.ip.core.enums.AreaTypeEnum;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.List;

/**
 * Administrative area node built from the area.csv dataset.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString(exclude = {"parent"}) // Avoid recursion when printing the tree.
public class Area {

    /** Global root node id (virtual). */
    public static final Integer ID_GLOBAL = 0;
    /** China root node id. */
    public static final Integer ID_CHINA = 1;

    /** Area identifier. */
    private Integer id;
    /** Area name. */
    private String name;
    /** Area type, see {@link AreaTypeEnum}. */
    private Integer type;

    /** Parent node. */
    @JsonManagedReference
    private Area parent;
    /** Children nodes. */
    @JsonBackReference
    private List<Area> children;

}
