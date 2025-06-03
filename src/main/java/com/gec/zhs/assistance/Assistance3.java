package com.gec.zhs.assistance;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-06-02
 * @description
 */
import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;

@AiService(wiringMode = AiServiceWiringMode.EXPLICIT,chatModel =  "qwenChatModel",chatMemory = "chatMemory")
public interface Assistance3 {

    String chat(String message);
}
