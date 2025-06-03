package com.gec.zhs.memory;

import com.gec.zhs.store.MongoBDMemoryStore;
import dev.langchain4j.memory.chat.ChatMemoryProvider;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.store.memory.chat.InMemoryChatMemoryStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-06-01
 * @description
 */
@Configuration
public class SeparateChatMemoryConfig {

    @Autowired
    private MongoBDMemoryStore mongoBDMemoryStore;

    @Bean
    public ChatMemoryProvider chatMemoryProvider() {
        return memoryId -> MessageWindowChatMemory
                .builder()
                .id(memoryId)
                // 提高记忆力，有内存溢出的隐患
                //.maxMessages(Integer.MAX_VALUE)
                .maxMessages(1000)
                //内存级别数据库，默认级别
                //.chatMemoryStore(new InMemoryChatMemoryStore())
                //存储在mongodb中
                .chatMemoryStore(mongoBDMemoryStore)
                .build();
    }
}
