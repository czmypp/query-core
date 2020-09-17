package com.disware.query.core.support;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.util.ArrayList;
import java.util.List;

/**
 * @author 4everlynn
 * @version V1.0
 * @date 2020-07-13
 */
public class PageMapping extends Page<ResultMapping> implements IPage<ResultMapping> {

    /**
     * 数组的映射器
     *
     * @param clazz 目标映射对象
     * @param <T>   目标类型
     * @return 结果
     */
    public <T> List<T> reflex(Class<T> clazz) {
        return reflex(clazz, false);
    }

    /**
     * 数组的映射器
     *
     * @param clazz 目标映射对象
     * @param <T>   目标类型
     * @return 结果
     */
    public <T> List<T> reflex(Class<T> clazz, boolean deep) {

        List<T> target = new ArrayList<>();

        for (ResultMapping resultMapping : this.getRecords()) {
            target.add(resultMapping.reflex(clazz, deep));
        }

        return target;
    }

    /**
     * @param clazz 类
     * @param deep  深度转化
     * @param <T>   类范型
     * @return Mybatis-Plus IPage
     */
    public <T> IPage<T> reflex2Paging(Class<T> clazz, boolean deep) {
        IPage<T> page = new Page<>();
        page.setRecords(reflex(clazz, deep));
        page.setCurrent(this.getCurrent());
        page.setSize(this.getSize());
        page.setTotal(this.getTotal());
        return page;
    }

    public <T> IPage<T> reflex2Paging(Class<T> clazz) {
        return reflex2Paging(clazz, false);
    }
}
