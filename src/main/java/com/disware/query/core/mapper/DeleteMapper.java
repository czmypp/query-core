package com.disware.query.core.mapper;

import com.disware.query.core.factory.DeleteFactory;
import com.disware.query.core.support.DeleteCondition;
import org.apache.ibatis.annotations.DeleteProvider;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.ResultType;

/**
 * 删除数据
 * @Author: clint
 * @Date: 2020/8/28 12:03
 */
public interface DeleteMapper {

    /**
     * 删除数据
     *
     * @Author: clint
     * @Date: 2020/8/28 12:03
     */
    @DeleteProvider(type = DeleteFactory.class, method = "delete")
    @ResultType(Integer.class)
    Integer delete(@Param("ew") DeleteCondition session);


}
