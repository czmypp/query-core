package com.disware.query.core.mapper;

import com.disware.query.core.factory.UpdateFactory;
import com.disware.query.core.support.UpdateCondition;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.ResultType;
import org.apache.ibatis.annotations.UpdateProvider;

/**
 * 更新数据
 *
 * @Author: clint
 * @Date: 2020/8/28 12:03
 */
public interface UpdateMapper {

    /**
     * 更新数据
     *
     * @Author: clint
     * @Date: 2020/8/28 12:03
     */
    @UpdateProvider(type = UpdateFactory.class, method = "update")
    @ResultType(Integer.class)
    Integer update(@Param("ew") UpdateCondition session);


}
