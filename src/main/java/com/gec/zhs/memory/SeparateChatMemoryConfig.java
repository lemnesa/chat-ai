package com.gec.zhs.memory;

import dev.langchain4j.memory.chat.ChatMemoryProvider;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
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

    @Bean
    public ChatMemoryProvider chatMemoryProvider() {
        return id -> MessageWindowChatMemory.builder().id(id).maxMessages(100).build();
    }
}
