package com.gec.zhs.assistant;

import dev.langchain4j.community.model.dashscope.QwenChatModel;
import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-08-18
 * @description
 */
@AiService(wiringMode = AiServiceWiringMode.EXPLICIT,
        chatModel = "qwenChatModel"
)
public interface AiAssistant {

    String chat(String message);

}
