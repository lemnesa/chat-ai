package com.gec.zhs.config;

import dev.langchain4j.community.model.dashscope.QwenChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-08-18
 * @description 低级的ai模型配置注入，只需要使用langchain4j代理配置好chatmodel的接口即可
 */
@Configuration
public class AiModelConfig {

//    @Bean
//    public QwenChatModel qwenChatModel(){
//        return QwenChatModel.builder()
//                .apiKey("sk-6229443564ea4dd5b8e157d43eadd89b")
//                .modelName("qwen-plus")
//                .baseUrl("https://dashscope.aliyuncs.com/compatible-mode/v1")
//                .build();
//    }

//    @Bean
//    public OpenAiChatModel openAiChatModel(){
//        return OpenAiChatModel.builder()
//                .apiKey("sk-6229443564ea4dd5b8e157d43eadd89b")
//                .modelName("gpt-3.5-turbo")
//                .baseUrl("https://api.deepseek.com")
//                .build();
//    }




}
