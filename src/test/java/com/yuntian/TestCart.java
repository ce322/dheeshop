package com.yuntian;

import com.yuntian.entity.Cart;

import com.yuntian.service.Impl.CartServiceImpl;
import org.springframework.boot.test.context.SpringBootTest;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
public class TestCart {
    @Autowired
    private CartServiceImpl cartService;

    @Test
    void testSelectAll(){
        //cartService.selectAll(1L);
    }

    @Test
    void testInsertCart(){
        Cart cart = new Cart();
        cart.setUserId(1);
        cart.setProductId(102);
        cart.setQuantity(2);
        cartService.insertCart(cart);
    }

    @Test
    void testInsertCartFirstTime() {
        // 准备测试数据
        Cart cart = new Cart();
        cart.setUserId(1);
        cart.setProductId(201);
        cart.setQuantity(2);  // 添加2件商品
        cartService.insertCart(cart);
    }

    @Test
    void testUpdateCart(){
        Cart cart = new Cart();
        cart.setCartId(1);
        cart.setQuantity(2);
        cartService.updateCart(cart);
    }

    @Test
    void testDeleteCart(){
        cartService.deleteCart(1);
    }

}
