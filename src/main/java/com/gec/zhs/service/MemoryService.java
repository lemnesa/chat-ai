package com.gec.zhs.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.gec.zhs.entity.pojo.Memory;
import org.springframework.ai.chat.messages.Message;

import java.util.List;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-04-13
 * @description
 */
public interface MemoryService extends IService<Memory> {

    void add(Integer userId, String conversationId, List<Message> messages);

    void clear(Integer userId, String conversationId);

    List<Message> get(Integer userId, String conversationId, int lastN);
}
