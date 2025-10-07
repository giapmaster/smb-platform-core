package com.giaphd.core.smb.framework.datapermission.core.rule;

import java.util.Set;

import net.sf.jsqlparser.expression.Alias;
import net.sf.jsqlparser.expression.Expression;

/** Data Permission Rule. */
public interface DataPermissionRule {

    /** get Table Names method. */
    Set<String> getTableNames();

    /** get Expression method. */
    Expression getExpression(String tableName, Alias tableAlias);

}





