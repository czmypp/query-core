package com.disware.query.core.support;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.segments.MergeSegments;

import java.util.Map;

/**
 * @author 4everlynn
 * @version V1.0
 * @date 2020-07-10
 */
public class GeniusQueryWrapper extends QueryWrapper<Object> {

    /**
     * 清空当前拼接的 SQL 段
     */
    void clearSegment() {
        this.expression = new MergeSegments();
    }

    /**
     * 将 Query Wrapper 转为实际的 SQL
     *
     * @param queryWrapper QueryWrapper
     * @return 实际的 SQL
     */
    public static <T> String elegant(QueryWrapper<T> queryWrapper) {
        Map paramNameValuePairs = queryWrapper.getParamNameValuePairs();
        String sqlSegment = queryWrapper.getSqlSegment();
        for (Object key : paramNameValuePairs.keySet()) {
            String real = key.toString();
            sqlSegment = sqlSegment
                    .replaceAll(StringWeapons.build("#\\{ew.paramNameValuePairs.{}\\}", real), "'"+paramNameValuePairs.get(real).toString()+"'");
        }
        return sqlSegment;
    }
}
