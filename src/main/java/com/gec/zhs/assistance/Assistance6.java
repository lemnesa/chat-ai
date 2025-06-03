package com.gec.zhs.assistance;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;
import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-06-02
 * @description
 */
@AiService(wiringMode = AiServiceWiringMode.EXPLICIT,chatModel =  "qwenChatModel",chatMemoryProvider = "chatMemoryProvider")
public interface Assistance6 {

    //@SystemMessage("你是gpt4,{{current_date}}")
    //@UserMessage("你是我的好朋友,{{message}}")
    @SystemMessage(fromResource = "my-prompt-template.txt")
    @UserMessage(fromResource = "userMessage.txt")
    String chat(@MemoryId Integer memoryId, @V("message") String message);
}
