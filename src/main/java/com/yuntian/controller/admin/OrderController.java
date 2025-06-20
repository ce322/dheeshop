package com.yuntian.controller.admin;

import com.yuntian.Vo.OrderVO;
import com.yuntian.entity.Order;
import com.yuntian.result.Result;
import com.yuntian.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/order")
public class OrderController {
    @Autowired
    private OrderService orderService;

    /**
     * 查询所有订单
     */
    @GetMapping("/all")
    public Result<List<Order>> getAllOrders() {
        List<Order> orders = orderService.selectAllOrder();
        return Result.success(orders);
    }

    /**
     * 根据用户ID查询订单
     */
    @GetMapping("/user/{userId}")
    public Result<List<Order>> getOrdersByUserId(@PathVariable Long userId) {
        List<Order> orders = orderService.selectOrderByUserId(userId);
        return Result.success(orders);
    }

    /**
     * 根据用户名查询订单
     */
    @GetMapping("/username")
    public Result<List<OrderVO>> getOrdersByUserName(@RequestParam String userName) {
        List<OrderVO> orderVOS = orderService.selectOrderByUserName(userName);
        return Result.success(orderVOS);
    }

    /**
     * 创建订单
     */
    @PostMapping("/create")
    public Result createOrder(@RequestBody Order order) {
        orderService.createOrder(order);
        return Result.success();
    }

    /**
     * 删除订单
     */
    @DeleteMapping("/delete/{orderId}")
    public Result deleteOrder(@PathVariable Integer orderId) {
        orderService.deleteOrder(orderId);
        return Result.success();
    }

    /**
     * 订单状态更新
     */
    @PutMapping("/updateStatus")
    public Result updateOrderStatus(@RequestBody Order order) {
        orderService.updateOrderStatus(order);
        return Result.success();
    }


}
