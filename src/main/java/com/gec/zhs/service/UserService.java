package com.gec.zhs.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.gec.zhs.entity.dto.UserDTO;
import com.gec.zhs.entity.pojo.User;
import com.gec.zhs.entity.vo.UserVO;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-04-13
 * @description
 */
public interface UserService extends IService<User> {


    int register(UserDTO userDTO);

    UserVO login(UserDTO userDTO);
}
