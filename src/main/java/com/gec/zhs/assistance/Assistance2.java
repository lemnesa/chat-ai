package com.gec.zhs.assistance;

import dev.langchain4j.service.spring.AiService;
import static dev.langchain4j.service.spring.AiServiceWiringMode.EXPLICIT;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-06-02
 * @description
 */
@AiService(wiringMode = EXPLICIT,chatModel = "qwenChatModel")
public interface Assistance2 {
    String chat(String message);
}
