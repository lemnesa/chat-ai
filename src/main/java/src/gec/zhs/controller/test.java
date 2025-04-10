package src.gec.zhs.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-04-10
 * @description
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/ai")
public class test {

    final ChatClient chatClient;

    @RequestMapping(value = "/chat",produces = "text/html;charset=utf-8")
    public Flux<String> callSpringAI(@RequestParam String chatId,@RequestParam String prompt) {
        return chatClient
                .prompt()
                .user(prompt)
                .stream()
                .content();
    }
}
