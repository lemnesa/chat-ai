package com.gec.zhs.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gec.zhs.entity.dto.UserDTO;
import com.gec.zhs.entity.pojo.User;
import com.gec.zhs.entity.vo.UserVO;
import com.gec.zhs.exception.ZhsException;
import com.gec.zhs.service.UserService;
import com.gec.zhs.mapper.UserMapper;
import com.gec.zhs.utils.ResultCodeEnum;
import com.gec.zhs.utils.UserIdContextHolder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-06-03
 * @description
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User>
    implements UserService{

    @Autowired
    private UserMapper userMapper;

    //    @Autowired
//    private RedisTemplate redisTemplate;
    @Override
    public int register(UserDTO userDTO) {
        if (userDTO.getUsername() == null || userDTO.getPassword() == null) {
            throw new ZhsException(ResultCodeEnum.FAIL);
        }
        User user = new User();
        BeanUtil.copyProperties(userDTO,user);
        return userMapper.insert(user);
    }

    @Override
    public UserVO login(UserDTO userDTO) {
        if (userDTO.getUsername() == null || userDTO.getPassword() == null) {
            throw new ZhsException(ResultCodeEnum.FAIL);
        }
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getUsername,userDTO.getUsername());
        queryWrapper.eq(User::getPassword,userDTO.getPassword());
        User user = userMapper.selectOne(queryWrapper);
        System.out.println(user);
        if(user == null){
            throw new ZhsException(401,"没有此用户");
        }
        String uuid = UUID.randomUUID().toString().replace("-", "");
        //暂时不介入redis
        //redisTemplate.opsForValue().set(user.getId(),user.getId());
        UserVO userVO = BeanUtil.copyProperties(user, UserVO.class);
        userVO.setUuid(uuid);
        return userVO;
    }
}




