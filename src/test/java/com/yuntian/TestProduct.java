package com.yuntian;


import com.github.pagehelper.PageInfo;
import com.yuntian.entity.Product;
import com.yuntian.service.Impl.ProductServiceImpl;
import org.springframework.boot.test.context.SpringBootTest;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;

@SpringBootTest
public class TestProduct {

    @Autowired
    private ProductServiceImpl productService;

    @Test
    void testSelectList() {
        // 查询第1页，6条数据
        PageInfo<Product> pageInfo = productService.list(null, null, 1, 6);
        System.out.println("总条数：" + pageInfo.getTotal());
        for (Product p : pageInfo.getList()) {
            System.out.println(p);
        }
    }

    @Test
    void testSelectByName() {
        PageInfo<Product> pageInfo = productService.list(null, "华为", 1, 10);
        System.out.println("总条数：" + pageInfo.getTotal());
        for (Product p : pageInfo.getList()) {
            System.out.println(p);
        }
    }

    @Test
    void testSelectByCategoryId() {
        PageInfo<Product> pageInfo = productService.list(1, null, 1, 10);
        System.out.println("总条数：" + pageInfo.getTotal());
        for (Product p : pageInfo.getList()) {
            System.out.println(p);
        }
    }

    @Test
    void testInsertProduct(){
        Product product = new Product();

        product.setProductName("华为手机111");
        product.setColor("红色");
        product.setModel("123456789");
        product.setPrice(new BigDecimal("12112"));
        product.setQuantity(100);
        product.setCategoryId(1);
        productService.insertProduct(product);
    }

    @Test
    void testUpdateProduct(){
        Product product = new Product();
        product.setProductId(101);
        product.setPrice(new BigDecimal("8889"));
        productService.updateProduct(product);
    }

    @Test
    void testDeleteProduct(){
        Product product = new Product();
        product.setProductStatus(0);
    }



}
