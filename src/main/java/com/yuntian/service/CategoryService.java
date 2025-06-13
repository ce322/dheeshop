package com.yuntian.service;

import com.yuntian.entity.Categories;

import java.util.List;

public interface CategoryService {
    /**
     * 查询所有分类
     * @return
     */
     List<Categories> selectList();

    /**
     * 新增分类
     * @param categories
     */
     void insertCategory(Categories categories);

    /**
     * 修改分类
     * @param categories
     */
    void updateCategory(Categories categories);

    /**
     * 删除分类
     * @param id
     */
    void deleteById(Integer id);


}
