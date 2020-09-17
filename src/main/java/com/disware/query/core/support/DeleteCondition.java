package com.disware.query.core.support;


import com.disware.query.core.layer.Callback;
import lombok.NonNull;
import lombok.SneakyThrows;
import weapon.Strings;

import java.util.concurrent.Callable;

/**
 * 删除
 *
 * @Author: clint
 * @Date: 2020/8/28 10:16
 */
@SuppressWarnings({"UnusedReturnValue", "WeakerAccess"})
public class DeleteCondition extends BaseSession {

    private DeleteCondition(Integer dialect) {
        super(dialect);
    }

    /**
     * 构建初始化
     *
     * @Author: clint
     * @Date: 2020/8/28 12:06
     */
    public static DeleteCondition create(Integer dialect) {
        return new DeleteCondition(dialect);
    }

    /**
     * 构建初始化
     *
     * @Author: clint
     * @Date: 2020/8/28 12:06
     */
    public static DeleteCondition create() {
        return new DeleteCondition(PSQL);
    }

    /**
     * set 模式
     *
     * @Author: clint
     * @Date: 2020/8/28 12:06
     */
    public DeleteCondition schema(String schema) {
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
    public DeleteCondition where(Callback<GeniusQueryWrapper> callback) {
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
    public DeleteCondition where(Callable<String> callback) {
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
     * @param clazz 类
     * @return self
     */
    public DeleteCondition delete(@NonNull Class<?> clazz) {
        DELETE_FROM(getTableName(clazz));
        return this;
    }


    /**
     * 构建插入对象
     *
     * @Author: clint
     * @Date: 2020/8/28 12:02
     */
    public String createSql() {
        return this.toString();
    }
}
