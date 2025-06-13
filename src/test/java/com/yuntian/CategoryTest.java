package com.yuntian;
import com.yuntian.entity.Categories;

import com.yuntian.service.Impl.CategoryServiceImpl;
import org.springframework.boot.test.context.SpringBootTest;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;

@SpringBootTest
public class CategoryTest {

    @Autowired
    private CategoryServiceImpl categoryService;

    @Test
    void testDeleteById(){
        categoryService.deleteById(6);
    }

    @Test
    void testSelect(){
        categoryService.selectList();
    }

    @Test
    void testInsert(){
        Categories categories = new Categories();
        categories.setCategoryName("测试类别");
        categoryService.insertCategory(categories);
    }

    @Test
    void testUpdate(){
        Categories categories = new Categories();
        categories.setCategoryId(7);
        categories.setCategoryName("测试类别1");
        categoryService.updateCategory(categories);
    }
}
