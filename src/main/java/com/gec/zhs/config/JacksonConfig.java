package com.gec.zhs.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.gec.zhs.utils.LangChainDateDeserializer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import java.util.Date;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-06-04
 * @description 日期类格式
 */
@Configuration
public class JacksonConfig {


    @Bean
    @Primary
    public ObjectMapper objectMapper() {
        ObjectMapper objectMapper = new ObjectMapper();
        SimpleModule module = new SimpleModule();

        // 注册自定义的日期反序列化器
        module.addDeserializer(Date.class, new LangChainDateDeserializer());
        objectMapper.registerModule(module);

        return objectMapper;
    }
}