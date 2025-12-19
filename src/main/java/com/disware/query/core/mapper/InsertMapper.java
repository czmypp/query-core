package com.disware.query.core.mapper;

import com.disware.query.core.factory.IntegerFactory;
import com.disware.query.core.support.InsertCondition;
import org.apache.ibatis.annotations.*;

/**
 * 插入数据
 * @Author: clint
 * @Date: 2020/8/28 12:03
 */
public interface InsertMapper {

    /**
     * 插入数据
     * @Author: clint
     * @Date: 2020/8/28 12:03
     */

    @ResultType(Integer.class)
    @InsertProvider(type = IntegerFactory.class, method = "insert")
    Integer insert(@Param("ew") InsertCondition session);


}
