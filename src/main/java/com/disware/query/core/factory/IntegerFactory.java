package com.disware.query.core.factory;

import com.disware.query.core.support.InsertCondition;
import org.apache.ibatis.annotations.Param;

public class IntegerFactory {

    /**
     * 动态插入数据
     * @Author: clint
     * @Date: 2020/8/28 12:05
     */
    public String insert(@Param("ew") InsertCondition session) {
        return session.createSql();
    }
}
