package com.yuntian;

import com.yuntian.entity.Order;


import com.yuntian.service.Impl.OrderServiceImpl;
import org.springframework.boot.test.context.SpringBootTest;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;



@SpringBootTest
public class TestOrder {
    @Autowired
    private OrderServiceImpl orderService;

    // 测试查询所有订单
    @Test
    void testSelectAll(){
        orderService.selectAllOrder();

    }

    // 测试根据用户ID查询订单
    @Test
    void testSelectOrderByUserId(){
       orderService.selectOrderByUserId(1L);
    }

    @Test
    void testInsertOrder(){
        Order order = new Order();
        order.setUserId(1L);
        orderService.createOrder(order);
    }

    @Test
    void testDeleteOrder(){
        orderService.deleteOrder(23);
    }

    @Test
    void testUpdateOrderStatus(){
        Order order = new Order();
        order.setOrderId(21);
        order.setIsConfirmed(1);
        order.setIsPaid(1);
        order.setIsShipped(1);
        orderService.updateOrderStatus(order);
    }

    @Test
    void testSelectOrderDetail(){
        orderService.getOrderDetail(25);
    }

    @Test
    void testConfirmOrder(){
        orderService.confirmOrder(1L);
    }

    @Test
    void testSelectOrderByUserName(){
        orderService.selectOrderByUserName("zhang");
    }




}