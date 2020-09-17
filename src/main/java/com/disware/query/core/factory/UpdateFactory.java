package com.disware.query.core.factory;

import com.disware.query.core.support.UpdateCondition;
import org.apache.ibatis.annotations.Param;

public class UpdateFactory {

    /**
     * 更新数据
     * @Author: clint
     * @Date: 2020/8/28 12:05
     */
    public String update(@Param("ew") UpdateCondition session) {
        return session.createSql();
    }
}
