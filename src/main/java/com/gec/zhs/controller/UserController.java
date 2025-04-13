package com.gec.zhs.controller;

import com.gec.zhs.entity.vo.UserVO;
import com.gec.zhs.service.UserService;
import com.gec.zhs.util.Result;
import com.gec.zhs.util.UserIdContextHolder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.gec.zhs.entity.dto.UserDTO;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-04-13
 * @description
 */
@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;

    //注册
    @PostMapping("/register")
    public Result<String> register(@RequestBody UserDTO userDTO){
        int register = userService.register(userDTO);
        return Result.ok(register>0?"注册成功":"注册失败");
    }

    //登陆
    @GetMapping("/login")
    public Result<UserVO> login(@RequestParam String username, @RequestParam
String password){
        UserDTO userDTO = new UserDTO();
        userDTO.setUsername(username);
        userDTO.setPassword(password);
        UserVO userVO = userService.login(userDTO);
        return Result.ok(userVO);
    }

    //退出
    @GetMapping("/logout")
    public Result<String> logout(){
        UserIdContextHolder.removeUserId();
        return Result.ok("退出成功");
    }
}
