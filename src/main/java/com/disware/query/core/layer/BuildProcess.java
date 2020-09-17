package com.disware.query.core.layer;

/**
 * @author 4everlynn
 * @version V1.0
 * @date 2019-05-20
 */
public interface BuildProcess<T> {
    /**
     * 构建
     *
     * @param target 构建目标
     * @return 字符串
     */
    String build(T target);
}
