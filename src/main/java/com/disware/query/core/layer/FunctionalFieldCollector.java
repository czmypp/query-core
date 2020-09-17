package com.disware.query.core.layer;

import java.io.Serializable;
import java.util.function.Function;

/**
 * 用于支持 Lambda 表示式
 *
 * @param <T>
 * @author 4everlynn
 */
public interface FunctionalFieldCollector<T> extends Serializable, Function<T, Object> {
}