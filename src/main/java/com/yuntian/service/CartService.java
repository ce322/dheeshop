package com.yuntian.service;

import com.yuntian.Dto.CartPageQueryDto;
import com.yuntian.Vo.CartVO;
import com.yuntian.entity.Cart;
import com.yuntian.result.PageResult;

import java.util.List;

public interface CartService {
    /**
     * 查询购物车列表
     *
     * @para
     * @return
     */
    PageResult selectAll(CartPageQueryDto cartPageQueryDto);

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
