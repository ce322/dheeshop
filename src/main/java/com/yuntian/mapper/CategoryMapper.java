package com.yuntian.mapper;

import com.yuntian.entity.Categories;

import java.util.List;

public interface CategoryMapper {

    void deleteById(Integer id);

    void insertCategory(Categories category);

    void updateCategory(Categories categories);

    List<Categories> selectList();
}
