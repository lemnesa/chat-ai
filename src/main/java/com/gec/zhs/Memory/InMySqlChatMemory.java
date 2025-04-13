package com.gec.zhs.Memory;

import cn.hutool.extra.spring.SpringUtil;
import com.gec.zhs.service.MemoryService;
import com.gec.zhs.service.impl.MemoryServiceImpl;
import com.gec.zhs.util.UserIdContextHolder;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.messages.Message;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-04-13
 * @description 将会话历史记录保存到数据库中
 */
@Component
public class InMySqlChatMemory implements ChatMemory {
    @Autowired
    private MemoryService memoryService;

//    @Autowired
//    private RedisTemplate redisTemplate;

    private Integer userId = 1;

    @Override
    public void add(String conversationId, List<Message> messages) {
        //Integer userId = UserIdContextHolder.getUserId();
//        System.out.println("userId:"+userId);

        if (userId != null && messages != null && !messages.isEmpty()) {
            memoryService.add(userId, conversationId, messages);
        }
    }

    @Override
    public List<Message> get(String conversationId, int lastN) {
        Integer userId = UserIdContextHolder.getUserId();
        if (userId != null) {
            return memoryService.get(userId, conversationId, lastN);
        }
        return List.of();
    }

    @Override
    public void clear(String conversationId) {
        Integer userId = UserIdContextHolder.getUserId();
        if (userId != null) {
            memoryService.clear(userId, conversationId);
        }
    }
}
