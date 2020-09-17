package com.disware.query.core.mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.disware.query.core.factory.QueryFactory;
import com.disware.query.core.support.QuerySession;
import com.disware.query.core.support.ResultMapping;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.ResultType;
import org.apache.ibatis.annotations.SelectProvider;

import java.util.List;

/**
 * @author 4everlynn
 * @version V1.0
 * @date 2020-07-10
 */
public interface QueryMapper {
    /**
     * 查询单个对象
     *
     * @param session 查询会话
     * @return ResultMapping
     */
    @SelectProvider(type = QueryFactory.class, method = "query")
    @ResultType(ResultMapping.class)
    ResultMapping one(@Param("ew") QuerySession session);

    /**
     * 分页查询数据
     *
     * @param session 查询会话
     * @param page    分页参数
     * @return ResultMapping
     */
    @SelectProvider(type = QueryFactory.class, method = "paging")
    @ResultType(ResultMapping.class)
    Page<ResultMapping> paging(@Param("ew") QuerySession session, IPage<ResultMapping> page);

    /**
     * 查询满足条件的list
     *
     * @Author: clint
     * @Date: 2020/9/17 15:54
     */
    @SelectProvider(type = QueryFactory.class, method = "list")
    @ResultType(ResultMapping.class)
    List<ResultMapping> list(@Param("ew") QuerySession session);
}
