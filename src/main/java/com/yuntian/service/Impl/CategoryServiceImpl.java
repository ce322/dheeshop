package com.yuntian.service.Impl;


import com.yuntian.entity.Categories;

import com.yuntian.mapper.CategoryMapper;
import com.yuntian.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {
    @Autowired
    private CategoryMapper categoryMapper;
    public List<Categories> selectList() {
       return categoryMapper.selectList();
    }



    //新增
    public void insertCategory(Categories categories) {
        categories.setCreateTime(LocalDateTime.now());
        categoryMapper.insertCategory(categories);
    }

    //修改
    public void updateCategory(Categories categories) {
        categories.setUpdateTime(LocalDateTime.now());
        categoryMapper.updateCategory(categories);
    }

    public void deleteById(Integer id) {
        try {
            categoryMapper.deleteById(id);
        }catch(DataAccessException e){
            if(e.getRootCause() instanceof SQLException){
                System.out.println("数据库异常"+e.getRootCause().getMessage());
                throw new RuntimeException("数据库异常");
            }
        }
    }


}
