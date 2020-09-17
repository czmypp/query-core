package com.disware.query.core.factory;

import com.disware.query.core.support.DeleteCondition;
import org.apache.ibatis.annotations.Param;

public class DeleteFactory {

    /**
     * 删除数据
     * @Author: clint
     * @Date: 2020/8/28 12:05
     */
    public String delete(@Param("ew") DeleteCondition session) {
        return session.createSql();
    }
}
