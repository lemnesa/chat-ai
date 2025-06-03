package com.gec.zhs;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-05-31
 * @description
 */
@SpringBootApplication
@EnableTransactionManagement
@EnableAspectJAutoProxy
public class ChatApplication {
    public static void main(String[] args) {
        SpringApplication.run(ChatApplication.class,args);
    }
}
