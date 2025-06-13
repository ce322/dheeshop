package com.yuntian.mapper;

import com.yuntian.Vo.CategoryStatVO;
import com.yuntian.entity.Product;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public interface ProductMapper {
    List<Product> selectList(Map<String, Object> params);

    void insertProduct(Product product);

    void updateProduct(Product product);

    void deleteProduct(Integer productId);


    @Select("SELECT product.quantity FROM product WHERE product_id = #{productId} ")
    Integer selectProductQuantity(Integer productId);

    BigDecimal getProductPrice(Integer productId);

    @Update("UPDATE product SET quantity = #{quantity} WHERE product_id = #{productId}")
    void updateProductPrice( Integer quantity,Integer productId);
}
