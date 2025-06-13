package com.yuntian.service;

import com.github.pagehelper.PageInfo;
import com.yuntian.entity.Product;

public interface ProductService {
    /**
     * 商品列表
     *
     * @param categoryId  分类id
     * @param productName 商品名称
     * @param pageNum     页码
     * @param pageSize    每页大小
     * @return
     */
    PageInfo<Product> list(Integer categoryId, String productName, int pageNum, int pageSize);

    /**
     * 商品新增
     *
     * @param product
     */
    void insertProduct(Product product);

    /**
     * 商品修改
     *
     * @param product
     */
    void updateProduct(Product product);

    /**
     * 商品删除
     *
     * @param product
     */
    void deleteProduct(Product product);
}
