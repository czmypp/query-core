package com.disware.query.core.support;


import com.disware.query.core.layer.Callback;
import lombok.NonNull;
import lombok.SneakyThrows;
import weapon.Strings;

import java.util.concurrent.Callable;

/**
 * 更新
 *
 * @Author: clint
 * @Date: 2020/8/28 10:16
 */
@SuppressWarnings({"UnusedReturnValue", "WeakerAccess"})
public class UpdateCondition extends BaseSession {

    private UpdateCondition(Integer dialect) {
        super(dialect);
    }

    /**
     * 构建初始化
     *
     * @Author: clint
     * @Date: 2020/8/28 12:06
     */
    public static UpdateCondition create(Integer dialect) {
        return new UpdateCondition(dialect);
    }

    /**
     * 构建初始化
     *
     * @Author: clint
     * @Date: 2020/8/28 12:06
     */
    public static UpdateCondition create() {
        return new UpdateCondition(PSQL);
    }

    /**
     * set 模式
     *
     * @Author: clint
     * @Date: 2020/8/28 12:06
     */
    public UpdateCondition schema(String schema) {
        if (schema != null)
            newSchema = schema;
        return this;
    }

    /**
     * where 条件
     *
     * @Author: clint
     * @Date: 2020/8/28 12:06
     */
    public UpdateCondition where(Callback<GeniusQueryWrapper> callback) {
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
    public UpdateCondition where(Callable<String> callback) {
        if (null == callback)
            return this;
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
    public <T> UpdateCondition update(T t) {
        Class<?> clazz = t.getClass();
        setClazz(t);
        UPDATE(getTableName(clazz));
        return this;
    }


    /**
     * 构建插入对象
     *
     * @Author: clint
     * @Date: 2020/8/28 12:02
     */
    public String createSql() {
        String[] columns = getColumnsFromClass(false);
        String sets[] = new String[columns.length];
        String[] values = getValuesFromClass();
        for (int i = 0; i < values.length; i++) {
            values[i]="'"+values[i]+"'";
            sets[i] = columns[i] + "=" + values[i];
        }
        SET(sets);
        return this.toString();
    }
}
