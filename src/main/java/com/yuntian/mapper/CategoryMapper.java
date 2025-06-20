package com.yuntian.mapper;

import com.yuntian.entity.Categories;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CategoryMapper {

    void deleteById(Integer id);

    void insertCategory(Categories category);

    void updateCategory(Categories categories);

    List<Categories> selectList();
}
