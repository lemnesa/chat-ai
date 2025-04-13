package com.gec.zhs.controller;

import com.gec.zhs.entity.vo.UserVO;
import com.gec.zhs.service.UserService;
import com.gec.zhs.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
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

    @PostMapping("/register")
    public Result<String> register(@RequestBody UserDTO userDTO){
        int register = userService.register(userDTO);
        return Result.ok(register>0?"注册成功":"注册失败");
    }

    @PostMapping("/login")
    public Result<UserVO> login(@RequestBody UserDTO userDTO){
        UserVO userVO = userService.login(userDTO);
        return Result.ok(userVO);
    }
}
