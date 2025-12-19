package com.disware.query.core.support;


import com.baomidou.mybatisplus.annotation.TableField;
import com.disware.query.core.layer.Callback;
import lombok.NonNull;
import lombok.SneakyThrows;
import weapon.Strings;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.concurrent.Callable;

/**
 * 插入
 *
 * @Author: clint
 * @Date: 2020/8/28 10:16
 */
@SuppressWarnings({"UnusedReturnValue", "WeakerAccess"})
public class InsertCondition extends BaseSession {

    private InsertCondition(Integer dialect) {
        super(dialect);
    }

    /**
     * 构建初始化
     *
     * @Author: clint
     * @Date: 2020/8/28 12:06
     */
    public static InsertCondition create(Integer dialect) {
        return new InsertCondition(dialect);
    }

    /**
     * 构建初始化
     *
     * @Author: clint
     * @Date: 2020/8/28 12:06
     */
    public static InsertCondition create() {
        return new InsertCondition(PSQL);
    }

    /**
     * set 模式
     *
     * @Author: clint
     * @Date: 2020/8/28 12:06
     */
    public InsertCondition schema(String schema) {
        if (schema != null) {
            newSchema = schema;
        }
        return this;
    }

    /**
     * where 条件
     *
     * @Author: clint
     * @Date: 2020/8/28 12:06
     */
    public InsertCondition where(Callback<GeniusQueryWrapper> callback) {
        whereCondition(callback);
        return this;
    }

    /**
     * where 条件
     *
     * @Author: clint
     * @Date: 2020/8/28 12:06
     */
    @SneakyThrows
    public InsertCondition where(Callable<String> callback) {
        if (null == callback) {
            return this;
        }
        String call = callback.call();
        if (!Strings.isNullOrEmpty(call))
            WHERE(call);
        return this;
    }

    /**
     * 入口类
     *
     * @return self
     */
    @SneakyThrows
    public <T> InsertCondition insert(T t) {
        setClazz(t);
        Class<?> clazz = t.getClass();
        INSERT_INTO(getTableName(clazz));
        return this;
    }


    public InsertCondition addColumns(String... columns) {
        INTO_COLUMNS(columns);
        return this;
    }

    public InsertCondition addColumnsValues(String... columns) {
        INTO_VALUES(columns);
        return this;
    }


    /**
     * sql拼接
     *
     * @Author: clint
     * @Date: 2020/8/28 12:02
     */
    public String createSql() {
        addColumns(getColumnsFromClass(false));
        addColumnsValues(getValuesFromClass());
        return this.toString();
    }
}
