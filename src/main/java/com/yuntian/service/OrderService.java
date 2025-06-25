package com.yuntian.service;

import com.yuntian.Dto.AdminOrderPageQueryDto;
import com.yuntian.Dto.OrderPageQueryDto;
import com.yuntian.Vo.admin.OrderVO;
import com.yuntian.entity.Order;
import com.yuntian.result.PageResult;

import java.util.List;
import java.util.Map;

public interface OrderService {

    /**
     * 查询所有订单
     *
     * @return
     */
    PageResult selectAllOrder(OrderPageQueryDto orderPageQueryDto);

    /**
     * 根据用户ID查询订单
     *
     * @param
     * @return
     */
    PageResult selectOrderByUserId(AdminOrderPageQueryDto adminOrderPageQueryDto);

    /**
     * 根据用户名查询订单
     *
     * @param userName
     * @return
     */
    List<OrderVO> selectOrderByUserName(String userName);

    /**
     * 创建订单
     *
     * @param order
     */
    void createOrder(Order order);

    /**
     * 删除订单
     *
     * @param orderId
     */
    void deleteOrder(Integer orderId);
    /**
     * 订单状态更新
     *
     * @param order
     */
    void updateOrderStatus(Order order);

    /**
     * 获取订单详情
     *
     * @param orderId
     * @return
     */
    Order getOrderDetail(Integer orderId);

    /**
     * 确认订单信息
     *
     * @param userId
     * @return
     */
    Map<String, Object> confirmOrder(Long userId);

    /**
     * 取消订单
     * @param orderId
     */

    void cancel(Integer orderId);

    /**
     * 统计订单数量
     * @return
     */
    Integer count();
}
