package com.yuntian.service.Impl;


import com.yuntian.Vo.CartVO;
import com.yuntian.Vo.OrderVO;
import com.yuntian.entity.Address;
import com.yuntian.entity.Order;
import com.yuntian.entity.OrderDetail;
import com.yuntian.mapper.*;
import com.yuntian.result.Result;
import com.yuntian.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderMapper orderMapper;

    @Autowired
    private OrderDetailMapper orderDetailMapper;

    @Autowired
    private ProductMapper productMapper;

    @Autowired
    private CartMapper cartMapper;
    @Autowired
    private AddressMapper addressMapper;

    // 查询所有订单（带详情）todo 分页查询
    public List<Order> selectAllOrder() {
        List<Order> orders = orderMapper.selectAllOrder();

        for (Order order : orders) {
            List<OrderDetail> details = orderDetailMapper.selectByOrderId(order.getOrderId());
            order.setOrderItems(details);
        }
        return orders;
    }

    // 根据用户ID查询订单 todo 分页查询
    public List<Order> selectOrderByUserId(Long userId) {
        List<Order> orders = orderMapper.selectOrderByUserId(userId);
        for (Order order : orders) {
            List<OrderDetail> details = orderDetailMapper.selectByOrderId(order.getOrderId());
            order.setOrderItems(details);
        }
        return orders;
    }

    //TODO根据用户名查询订单 todo 分页查询
    public List<OrderVO> selectOrderByUserName(String userName) {
        List<OrderVO> orders = orderMapper.selectOrderByUserName(userName);
        return orders;
    }

    private void setDefaultValue(Order order) {
        //TODO 将状态改为一个字段
        LocalDateTime now = LocalDateTime.now();
        if (order.getOrderTime() == null) {
            order.setOrderTime(now);
        }
        if (order.getIsConfirmed() == null) {
            order.setIsConfirmed(0); // 默认未确认
        }
        if (order.getIsPaid() == null) {
            order.setIsPaid(0); // 默认未付款
        }
        if (order.getIsShipped() == null) {
            order.setIsShipped(0); // 默认未发货
        }
        order.setCreateTime(now);
        order.setUpdateTime(now);

        // 处理各种状态的时间
        if (order.getIsConfirmed() == 1 && order.getConfirmTime() == null) {
            order.setConfirmTime(now);
        }
        if (order.getIsPaid() == 1 && order.getPaymentTime() == null) {
            order.setPaymentTime(now);
        }
        if (order.getIsShipped() == 1 && order.getShippingTime() == null) {
            order.setShippingTime(now);
        }
    }

    // 创建订单
    @Transactional
    public void createOrder(Order order) {
        //查询购物车信息，提交购物车来创建订单
        if(order.getUserId() == null) {
            System.out.println("用户id为空");
        }
        List<CartVO> cartVOS = cartMapper.selectAll(order.getUserId());
        if(cartVOS == null || cartVOS.isEmpty()){
            System.out.println("购物车为空");
        }
        // 填充订单默认信息
        setDefaultValue(order);
        // 填充订单详情
        List<OrderDetail> orderDetails = new ArrayList<>();
        BigDecimal totalAmount = BigDecimal.ZERO;
        for(CartVO cart : cartVOS){
            // 查询商品价格（避免用户恶意提交自己写的单价）
            BigDecimal price = productMapper.getProductPrice(cart.getProductId());
            OrderDetail detail = new OrderDetail();
            detail.setProductId(cart.getProductId());
            detail.setQuantity(cart.getQuantity());
            detail.setPrice(price);
            detail.setCreateTime(LocalDateTime.now());
            orderDetails.add(detail);
            // 累加总金额（单价*数量）
            totalAmount = totalAmount.add(price.multiply(BigDecimal.valueOf(cart.getQuantity())));
        }
        order.setTotalAmount(totalAmount);
        // 插入订单
            //插入地址
        Long userId = order.getUserId();
        Address address = addressMapper.selectAddressByUserId(userId);
        order.setAddressId(address.getAddressId());
        // 插入订单
        orderMapper.insertOrder(order);



        // 插入订单详情
        for(OrderDetail detail : orderDetails){
            detail.setOrderId(order.getOrderId());
            //TODO 更新库存数量
            Integer quantity = detail.getQuantity();
            Integer productId = detail.getProductId();
            Integer old = productMapper.selectProductQuantity(productId);
            if(old < quantity){
                System.out.println("库存不足");
            }
            Integer newQuantity = old - quantity;
            productMapper.updateProductPrice(newQuantity, productId);
        }
        orderDetailMapper.batchInsert(orderDetails);

        //清空购物车
        cartMapper.deleteCartByUserId(order.getUserId());
    }

    // 删除订单
    public void deleteOrder(Integer orderId) {
        orderMapper.deleteOrder(orderId);
    }


    // 订单状态更新
    public void updateOrderStatus(Order order) {
        Order dbOrder = orderMapper.selectOrderByOrderId(order.getOrderId());

        /*// 验证操作有效性
        if (order.getIsPaid() != null && order.getIsPaid() == 1) {
            if (dbOrder.getIsConfirmed() == null || dbOrder.getIsConfirmed() == 0) {
                return Result.error("请先确认订单再付款");
            }
        }

        if (order.getIsShipped() != null && order.getIsShipped() == 1) {
            if (dbOrder.getIsPaid() == null || dbOrder.getIsPaid() == 0) {
                return Result.error("请先完成付款再发货");
            }
        }*/

        // 设置更新时间
        order.setUpdateTime(LocalDateTime.now());

        // 如果状态发生变化，设置对应的时间
        if (order.getIsConfirmed() != null && order.getIsConfirmed() == 1) {
            order.setConfirmTime(LocalDateTime.now());
        }
        if (order.getIsPaid() != null && order.getIsPaid() == 1) {
            order.setPaymentTime(LocalDateTime.now());
        }
        if (order.getIsShipped() != null && order.getIsShipped() == 1) {
            order.setShippingTime(LocalDateTime.now());
        }

        orderMapper.updateOrderStatus(order);
    }

    // 获取订单详情
    public Order getOrderDetail(Integer orderId) {
        Order order = orderMapper.selectOrderByOrderId(orderId);
        if (order == null) {
            System.out.println("订单不存在");
        }

        List<OrderDetail> details = orderDetailMapper.selectByOrderId(orderId);
        order.setOrderItems(details);

        return order;
    }

    @Transactional
    //确认订单信息
    public Map<String, Object> confirmOrder(Long userId) {
        if(userId == null){
            System.out.println("用户id为空");
        }
        //查询购物车信息
        List<CartVO> cartVOS = cartMapper.selectAll(userId);
        if(cartVOS == null || cartVOS.isEmpty()){
            System.out.println("购物车为空");
        }
        //返回地址信息
        Address address = addressMapper.selectAddressByUserId(userId);
        Map<String, Object> confirmData = new HashMap<>();
        confirmData.put("cartItems", cartVOS);
        confirmData.put("address", address);
        return confirmData;
    }

    /**
     * 取消订单
     * @param orderId
     */
    public void cancel(Integer orderId) {
        Order order = new Order();
        order.setOrderId(orderId);
        order.setIsConfirmed(0);
        order.setUpdateTime(LocalDateTime.now());
        orderMapper.cancel(order);

    }


    //查询订单总金额
    private BigDecimal getTotalAmount(Integer orderId) {
        BigDecimal totalAmount = orderMapper.getTotalAmount(orderId);
        return totalAmount;
    }


}
