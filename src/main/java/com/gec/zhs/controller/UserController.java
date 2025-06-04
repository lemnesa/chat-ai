package com.gec.zhs.controller;

import com.gec.zhs.entity.dto.UserDTO;
import com.gec.zhs.entity.vo.UserVO;
import com.gec.zhs.service.UserService;
import com.gec.zhs.utils.Result;
import com.gec.zhs.utils.UserIdContextHolder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-06-03
 * @description
 */
@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;

    //注册
    @PostMapping("/register")
    public Result<String> register(@RequestBody UserDTO userDTO) {
        int register = userService.register(userDTO);
        return Result.ok(register > 0 ? "注册成功" : "注册失败");
    }

    //登陆
    @PostMapping("/login")
    public Result<UserVO> login(@RequestBody UserDTO userDTO) {
        UserVO userVO = userService.login(userDTO);
        return Result.ok(userVO);
    }

    //退出
    @GetMapping("/logout")
    public Result<String> logout() {
        UserIdContextHolder.removeUserId();
        return Result.ok("退出成功");
    }
}
