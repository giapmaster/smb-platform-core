package com.giaphd.core.smb.framework.tenant.core.db;

import com.giaphd.core.smb.framework.tenant.config.TenantProperties;
import com.giaphd.core.smb.framework.tenant.core.aop.TenantIgnore;
import com.giaphd.core.smb.framework.tenant.core.context.TenantContextHolder;
import com.baomidou.mybatisplus.core.metadata.TableInfo;
import com.baomidou.mybatisplus.core.metadata.TableInfoHelper;
import com.baomidou.mybatisplus.extension.plugins.handler.TenantLineHandler;
import com.baomidou.mybatisplus.extension.toolkit.SqlParserUtils;
import net.sf.jsqlparser.expression.Expression;
import net.sf.jsqlparser.expression.LongValue;

import java.util.HashMap;
import java.util.Map;

/**
 * Database-level multi-tenant handler backed by MyBatis Plus.
 */
public class TenantDatabaseInterceptor implements TenantLineHandler {

    /**
     * Tables that should bypass tenant isolation.
     *
     * KEY: table name
     * VALUE: whether the table is ignored
     */
    private final Map<String, Boolean> ignoreTables = new HashMap<>();

    public TenantDatabaseInterceptor(TenantProperties properties) {
        // Different databases vary in case sensitivity, so store both variants.
        properties.getIgnoreTables().forEach(table -> {
            addIgnoreTable(table, true);
        });
        // OracleKeyGenerator queries DUAL to generate primary keys; the tenant column should not be appended here.
        addIgnoreTable("DUAL", true);
    }

    @Override
    public Expression getTenantId() {
        return new LongValue(TenantContextHolder.getRequiredTenantId());
    }

    @Override
    public boolean ignoreTable(String tableName) {
        // Case 1: tenant isolation is disabled globally.
        if (TenantContextHolder.isIgnore()) {
            return true;
        }
        // Case 2: table-level ignore configuration.
        tableName = SqlParserUtils.removeWrapperSymbol(tableName);
        Boolean ignore = ignoreTables.get(tableName.toLowerCase());
        if (ignore == null) {
            ignore = computeIgnoreTable(tableName);
            synchronized (ignoreTables) {
                addIgnoreTable(tableName, ignore);
            }
        }
        return ignore;
    }

    private void addIgnoreTable(String tableName, boolean ignore) {
        ignoreTables.put(tableName.toLowerCase(), ignore);
        ignoreTables.put(tableName.toUpperCase(), ignore);
    }

    private boolean computeIgnoreTable(String tableName) {
        // If MyBatis cannot locate the table, it is outside the project and should not be intercepted.
        TableInfo tableInfo = TableInfoHelper.getTableInfo(tableName);
        if (tableInfo == null) {
            return true;
        }
        // Entities extending TenantBaseDO must never be ignored.
        if (TenantBaseDO.class.isAssignableFrom(tableInfo.getEntityType())) {
            return false;
        }
        // Entities annotated with @TenantIgnore bypass tenant isolation.
        TenantIgnore tenantIgnore = tableInfo.getEntityType().getAnnotation(TenantIgnore.class);
        return tenantIgnore != null;
    }

}
