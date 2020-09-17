package com.disware.query.core.layer;

import com.disware.query.core.support.StringWeapons;
import lombok.NonNull;
import weapon.KeyWeapons;

/**
 * @author 4everlynn
 * @version V1.0
 * @date 2020-07-13
 */
public interface DialectProcessor {
    /**
     * 为字段设置别名
     *
     * @param field   字段名称
     * @param dialect 目标方言
     * @return 字段别名
     */
    String getAlias(String field, Integer dialect);

    /**
     * 获取带表名称的字段(使用 SQL Alias)
     *
     * @param table   表名称
     * @param field   字段名称
     * @param dialect SQL 方言
     * @return 带表名称的字段
     */
    default String getFieldWithTableName(@NonNull String table, @NonNull String field, @NonNull Integer dialect) {
        return getFieldWithTableName(table, field, dialect, true);
    }

    /**
     * 获取带表名称的字段(使用 SQL Alias)
     *
     * @param table   表名称
     * @param field   字段名称
     * @param dialect SQL 方言
     * @param as      是否添加字段别名
     * @return 带表名称的字段
     */
    default String getFieldWithTableName(@NonNull String table, @NonNull String field, @NonNull Integer dialect, boolean as) {
        // 消除原有方言的影响
        field = field
                .replaceAll("\"", "")
                .replaceAll("`", "");
        if (as) {
            return StringWeapons.build("{}.{} as {}", table, getAlias(field, dialect),
                    getAlias(StringWeapons.build("{}_{}", table.substring(table.indexOf(".") + 1), KeyWeapons.convertLine(field)), dialect));
        } else {
            return StringWeapons.build("{}.{}", table, getAlias(field, dialect));
        }
    }

    default String getFieldWithTableName(@NonNull String field, @NonNull Integer dialect, boolean as) {
        // 消除原有方言的影响
        field = field.replaceAll("\"", "").replaceAll("`", "");
        if (as) {
            return StringWeapons.build("{}.{} as {}", getAlias(field, dialect),
                    getAlias(StringWeapons.build("{}_{}", KeyWeapons.convertLine(field)), dialect));
        } else {
            return StringWeapons.build("{}", getAlias(field, dialect));
        }
    }

}
