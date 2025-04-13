package com.gec.zhs.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gec.zhs.Memory.InMySqlChatMemory;
import com.gec.zhs.service.MemoryService;
import org.springframework.ai.chat.messages.Message;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.gec.zhs.dao.MemoryMapper;
import com.gec.zhs.entity.pojo.Memory;

import java.util.List;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-04-13
 * @description
 */
@Service
public class MemoryServiceImpl extends ServiceImpl<MemoryMapper, Memory>
    implements MemoryService {

    @Autowired
    private MemoryMapper memoryMapper;

    //添加记忆
    @Override
    public void add(Integer userId, String conversationId, List<Message> messages) {
        Memory memory = new Memory();
        memory.setUid(userId);
        memory.setChatId(conversationId);
        memory.setMessage(messages);
        memoryMapper.insert(memory);
    }

    //删除记忆
    @Override
    public void clear(Integer userId, String conversationId) {
        LambdaQueryWrapper<Memory> queryWrapper =  new LambdaQueryWrapper<>();
        queryWrapper.eq(Memory::getUid,userId).eq(Memory::getChatId,conversationId);
        memoryMapper.delete(queryWrapper);
    }

    //获取记忆
    @Override
    public List<Message> get(Integer userId, String conversationId, int lastN) {
        LambdaQueryWrapper<Memory> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Memory::getUid,userId).eq(Memory::getChatId,conversationId);
        Memory memory = memoryMapper.selectOne(queryWrapper);
        List<Message> all = memory.getMessage();
        return all != null ? all.stream().skip((long)Math.max(0, all.size() - lastN)).toList() : List.of();
    }
}




