package com.disware.query.core.layer;

import com.disware.query.core.support.GeniusQueryWrapper;
import com.disware.query.core.support.QuerySession;

/**
 * @author 4everlynn
 * @version V1.0
 * @date 2020-07-10
 */
@SuppressWarnings("UnusedReturnValue")
public interface Joinable {

    /**
     * 左关联一张表
     *
     * @param clazz 目标表对应的实体类
     * @param <T>   范型
     * @return Joinable 作条件拼接处理
     */
    <T> Joinable join(Class<T> clazz);

    /**
     * 使用 mybatis-plus Query Wrapper 来拼接条件
     *
     * @param callback 带有 Query Wrapper 的 Callback
     * @return QuerySession
     */
    QuerySession on(Callback<GeniusQueryWrapper> callback);

    /**
     * 拼接出 条件 A = 条件 B 的这种语法
     * 注意!, 如果实体类结构如果采用的继承的机制，
     * 父类字段的拼接不能使用此方法
     *
     * @param left  等于号左边的字段
     * @param right 等于号右边的字段
     * @param <L>   左边字段对应的实体类型
     * @param <R>   右边字段对应的实体类型
     * @return QuerySession
     */
    <L, R> QuerySession on(FunctionalFieldCollector<L> left, FunctionalFieldCollector<R> right);

    /**
     * 语法糖，使用当前关联的表的主键作为左边的字段名称，通过此函数指定右边字段名称
     *
     * @param right 右边字段
     * @param <R>   右边字段对应的名称
     * @return QuerySession
     */
    <R> QuerySession on(FunctionalFieldCollector<R> right);

}
