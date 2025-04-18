package com.gec.zhs.configuration;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gec.zhs.Memory.InMySqlChatMemory;
import com.gec.zhs.Memory.InRedisChatMemory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.InMemoryChatMemory;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-04-10
 * @description
 */
@Configuration
public class CommonConfiguration {

//    @Autowired
//    private StringRedisTemplate redisTemplate;
//
//    @Autowired
//    private ObjectMapper objectMapper;

    /**
     * InMemoryChatMemory 记忆存储在内存当中
     * InRedisChatMemory 记忆存储在redis当中
     * InMySqlChatMemory 记忆存储在mysql当中
     * @return
     */
    @Bean
    public ChatMemory chatMemory(){
        return new InMemoryChatMemory();
        //return new InRedisChatMemory(redisTemplate,objectMapper);
        //return new InMySqlChatMemory();
    }

    @Bean
    public ChatClient chatClient(OllamaChatModel model,ChatMemory chatMemory){
        return ChatClient
                .builder(model)
                .defaultSystem("你是deepseek-r1:7b模型")
                .defaultAdvisors(
                        new SimpleLoggerAdvisor(),
                        new MessageChatMemoryAdvisor(chatMemory)
                )
                .build();
    }
}
