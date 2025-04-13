package com.gec.zhs;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-04-10
 * @description
 */
@SpringBootApplication
@MapperScan("com.gec.zhs.dao")
public class ChatApplication {
    public static void main(String[] args) {
        SpringApplication.run(ChatApplication.class, args);
    }
}
