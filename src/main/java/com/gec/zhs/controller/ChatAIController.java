package com.gec.zhs.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

import static org.springframework.ai.chat.client.advisor.AbstractChatMemoryAdvisor.CHAT_MEMORY_CONVERSATION_ID_KEY;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-04-10
 * @description
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/ai")
public class ChatAIController {

    final ChatClient chatClient;

    /**
     * 普通聊天
     * @param chatId
     * @param prompt
     * @return
     */
    @RequestMapping(value = "/chat",produces = "text/html;charset=utf-8")
    public Flux<String> callSpringAI(@RequestParam String chatId,@RequestParam String prompt) {
        return chatClient
                .prompt()
                .user(prompt)
                .advisors(a->a.param(CHAT_MEMORY_CONVERSATION_ID_KEY,chatId))
                .stream()
                .content();
    }


}
