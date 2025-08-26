package com.gec.zhs;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-08-13
 * @description
 */
@SpringBootApplication
@EnableAspectJAutoProxy
@EnableConfigurationProperties
@EnableFeignClients
public class AiAssistantApplication {
    public static void main(String[] args) {
        SpringApplication.run(AiAssistantApplication.class, args);
    }
}
