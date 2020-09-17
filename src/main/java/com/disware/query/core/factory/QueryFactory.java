package com.disware.query.core.factory;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.disware.query.core.support.QuerySession;
import com.disware.query.core.support.ResultMapping;
import org.apache.ibatis.annotations.Param;

/**
 * @author 4everlynn
 * @version V1.0
 * @date 2020-07-10
 */
public class QueryFactory {

    public String query(@Param("ew") QuerySession session) {
        return session.elegant();
    }

    public String paging(@Param("ew") QuerySession session, IPage<ResultMapping> page) {
        return session.elegant();
    }

    public String list(@Param("ew") QuerySession session) {
        return session.elegant();
    }

}
