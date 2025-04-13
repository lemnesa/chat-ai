package com.gec.zhs.Memory;

import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.messages.Message;

import java.util.List;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-04-13
 * @description 将会话历史记录保存到数据库中
 */
public class InMySqlChatMemory implements ChatMemory {
    @Override
    public void add(String conversationId, List<Message> messages) {

    }

    @Override
    public List<Message> get(String conversationId, int lastN) {
        return null;
    }

    @Override
    public void clear(String conversationId) {

    }
}
