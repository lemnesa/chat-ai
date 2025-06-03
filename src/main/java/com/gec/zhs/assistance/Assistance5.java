package com.gec.zhs.assistance;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-06-02
 * @description
 */
@AiService(wiringMode = AiServiceWiringMode.EXPLICIT,chatModel = "qwenChatModel",chatMemoryProvider = "chatMemoryProvider")
public interface Assistance5 {

   //@SystemMessage(fromResource = "my-prompt-template.txt")
    @SystemMessage("你原本是阿里的qwen模型，现在你以QVQ模型自称,{{current_date}}")
    String chat(@MemoryId Integer memoryId, @UserMessage String message);
}
