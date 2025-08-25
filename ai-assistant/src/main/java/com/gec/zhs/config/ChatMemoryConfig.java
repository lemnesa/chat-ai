package com.gec.zhs.config;

import com.gec.zhs.store.MongoDBChatStore;
import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.ChatMemoryProvider;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-08-19
 * @description
 */
@Configuration
public class ChatMemoryConfig {

    @Autowired
    private MongoDBChatStore mongoDBChatStore;

    @Bean
    public ChatMemoryProvider chatMemoryProvider(){
        return memoryId -> MessageWindowChatMemory
                .builder()
                .maxMessages(100)
                .id(memoryId)
                .chatMemoryStore(mongoDBChatStore)
                .build();
    }

}
