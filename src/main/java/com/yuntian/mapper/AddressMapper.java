package com.yuntian.mapper;

import com.yuntian.entity.Address;
import org.apache.ibatis.annotations.Select;
import org.springframework.boot.autoconfigure.amqp.RabbitConnectionDetails;

public interface AddressMapper {


    Address selectAddressByUserId(Long userId);
}
