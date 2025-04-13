package com.gec.zhs.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gec.zhs.entity.dto.UserDTO;
import com.gec.zhs.entity.pojo.User;
import com.gec.zhs.entity.vo.UserVO;
import com.gec.zhs.exception.ZhsException;
import com.gec.zhs.service.UserService;
import com.gec.zhs.util.UserIdContextHolder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import com.gec.zhs.dao.UserMapper;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-04-13
 * @description
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User>
    implements UserService {

    @Autowired
    private UserMapper userMapper;

//    @Autowired
//    private RedisTemplate redisTemplate;
    @Override
    public int register(UserDTO userDTO) {
        if (userDTO.getUsername() == null || userDTO.getPassword() == null) {
            throw new ZhsException(400,"用户名或密码为空");
        }
        User user = new User();
        BeanUtil.copyProperties(userDTO,user);
        return userMapper.insert(user);
    }

    @Override
    public UserVO login(UserDTO userDTO) {
        if (userDTO.getUsername() == null || userDTO.getPassword() == null) {
            throw new ZhsException(400,"用户名或密码为空");
        }
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getUsername,userDTO.getUsername());
        queryWrapper.eq(User::getPassword,userDTO.getPassword());
        User user = userMapper.selectOne(queryWrapper);
        System.out.println(user);
        if(user == null){
            throw new ZhsException(401,"没有此用户");
        }
        UserIdContextHolder.setUserId(user.getId());
        //redisTemplate.opsForValue().set(user.getId(),user.getId());
        return BeanUtil.copyProperties(user,UserVO.class);
    }
}




