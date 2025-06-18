package com.yuntian.controller.admin;

import com.yuntian.Dto.UserPageQueryDto;
import com.yuntian.entity.User;
import com.yuntian.result.PageResult;
import com.yuntian.result.Result;
import com.yuntian.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//对用户进行管理的Controller
@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * 查询用户列表
     * @param userPageQueryDto
     * @return
     */
    @GetMapping("/list")
    public Result<PageResult> List(UserPageQueryDto userPageQueryDto){
        PageResult pageResult = userService.selectUserList(userPageQueryDto);
        return Result.success(pageResult);
    }
}
