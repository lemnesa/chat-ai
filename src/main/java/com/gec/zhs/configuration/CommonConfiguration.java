package com.gec.zhs.configuration;

import com.gec.zhs.Memory.InMySqlChatMemory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.InMemoryChatMemory;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-04-10
 * @description
 */
@Configuration
public class CommonConfiguration {

    //存储在内存的聊天记忆
//    @Bean
//    public ChatMemory chatMemory() {
//        return new InMemoryChatMemory();
//    }
    //存储在mysql的聊天记忆
    @Bean
    public ChatMemory chatMemory(){
        return new InMySqlChatMemory();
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
