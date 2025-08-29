package com.gec.zhs.assistant;

import dev.langchain4j.community.model.dashscope.QwenChatModel;
import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;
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
        chatModel = "qwenChatModel",
        chatMemoryProvider = "chatMemoryProvider",
        tools = {"calculatedTools", "appointmentTools"},
        contentRetriever = "contentRetriever")
public interface AiAssistant {

    String chat(String message);

    @SystemMessage("你是一个高校研发出来的ai，需要帮助学生们解决他们的问题,今天是{{current_date}}")
    String memoryChat(@MemoryId String memoryId, @UserMessage String message);

    @SystemMessage(fromResource = "my-prompt.text")
    @UserMessage("你是我的好朋友，用潮汕话来回答我的问题,{{message}}")
    String promptChat(@MemoryId Integer memoryId, @V("message") String message);


    @SystemMessage(fromResource = "my-prompt.text")
    @UserMessage(fromResource = "user-promtp.txt")
    String promptChat2(@MemoryId Integer memoryId, @V("message") String message);

    @SystemMessage(fromResource = "Agent-prompt-template.txt")
    String agentChat(@MemoryId Integer memoryId, @UserMessage String message);

}
