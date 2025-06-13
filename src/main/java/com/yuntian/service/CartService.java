package com.yuntian.service;

import com.yuntian.Vo.CartVO;
import com.yuntian.entity.Cart;

import java.util.List;

public interface CartService {
    /**
     * 查询购物车列表
     *
     * @param userId 用户id
     * @return
     */
    public List<CartVO> selectAll(Long userId);

    /**
     * 加入购物车
     *
     * @param cart
     */
    public void insertCart(Cart cart);

    /**
     * 修改购物车
     *
     * @param cart
     */
    public void updateCart(Cart cart);

    /**
     * 删除购物车
     *
     * @param cartId
     */
    public void deleteCart(Integer cartId);

    /**
     * 清空购物车
     *
     * @param userId
     */
    public void deleteCartByUserId(Long userId);


    /**
     * 批量删除购物车
     *
     * @param ids
     */
    public void deleteCartByIds(List<Integer> ids);
}
