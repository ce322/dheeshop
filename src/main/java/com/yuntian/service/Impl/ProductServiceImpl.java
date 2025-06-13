package com.yuntian.service.Impl;


import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.yuntian.entity.Product;
import com.yuntian.mapper.ProductMapper;
import com.yuntian.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ProductServiceImpl implements ProductService {

    //查询商品列表
    @Autowired
    private ProductMapper productMapper;
    public PageInfo<Product> list(Integer categoryId, String productName, int pageNum, int pageSize) {
        Map<String, Object> params = new HashMap<>();
        params.put("categoryId", categoryId);
        params.put("productName", productName);

        // 开启分页（紧跟下一条查询有效）
        PageHelper.startPage(pageNum, pageSize);
        List<Product> products = productMapper.selectList(params);
        return new PageInfo<>(products);
    }

    //商品新增
    public void insertProduct(Product product) {
        product.setCreateTime(LocalDateTime.now());
        productMapper.insertProduct(product);
    }

    //商品修改
    public void updateProduct(Product product) {
        product.setUpdateTime(LocalDateTime.now());
        productMapper.updateProduct(product);
    }

    //商品删除
    public void deleteProduct(Product product) {
        product.setProductStatus(0);
        product.setUpdateTime(LocalDateTime.now());
    }



}
