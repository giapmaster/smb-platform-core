package com.giaphd.core.smb.framework.datapermission.core.rule;

import java.util.List;

/** Data Permission Rule Factory. */
public interface DataPermissionRuleFactory {

    /** get Data Permission Rules method. */
    List<DataPermissionRule> getDataPermissionRules();

    /** get Data Permission Rule method. */
    List<DataPermissionRule> getDataPermissionRule(String mappedStatementId);

}





