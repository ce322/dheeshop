package com.yuntian.util;

import java.time.LocalDateTime;
import java.time.ZoneOffset;

public class IdUtil {
    //生成随机ID
    public long getRandomId(){
        //获取当前时间戳
        return System.currentTimeMillis();
    }
}
