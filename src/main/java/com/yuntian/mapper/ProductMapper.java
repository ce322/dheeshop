package com.yuntian.mapper;

import com.github.pagehelper.Page;
import com.yuntian.Dto.ProductPageQueryDto;
import com.yuntian.Vo.CategoryStatVO;
import com.yuntian.entity.Product;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;


@Mapper
public interface ProductMapper {
    Page<Product> selectList(ProductPageQueryDto productPageQueryDto);

    void insertProduct(Product product);

    void updateProduct(Product product);

    void deleteProduct(Integer productId);


    @Select("SELECT product.quantity FROM product WHERE product_id = #{productId} ")
    Integer selectProductQuantity(Integer productId);

    BigDecimal getProductPrice(Integer productId);

    @Update("UPDATE product SET quantity = #{quantity} WHERE product_id = #{productId}")
    void updateProductPrice( Integer quantity,Integer productId);
}
