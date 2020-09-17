package com.disware.query.core.layer;

/**
 * @author 4everlynn
 * @version V1.0
 * @date 2020-07-10
 */
public interface Callback<T> {
    /**
     * 回调传递一个动态类型的对象
     *
     * @param t 动态类型的对象
     */
    void call(T t);
}
