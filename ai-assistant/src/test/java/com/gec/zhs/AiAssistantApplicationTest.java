package com.gec.zhs;

import com.alibaba.dashscope.assistants.Assistant;
import com.gec.zhs.assistant.AiAssistant;
import dev.langchain4j.community.model.dashscope.QwenChatModel;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.service.AiServices;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import java.time.Duration;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-08-18
 * @description
 */
@SpringBootTest(classes = AiAssistantApplication.class)
public class AiAssistantApplicationTest {

    @Autowired
    private OpenAiChatModel openAiChatModel;
    @Autowired
    private QwenChatModel qwenChatModel;

    @Value("test")
    private String test;

    @Test
    public void test20() {
        System.out.println("test:" + test);
    }

    @Test
    public void test() {
        String message = "你是谁";
        String response = openAiChatModel.chat(message);
        System.out.println(response);
    }

    @Test
    public void test2() {
        String message = "你是谁";
        String response = qwenChatModel.chat(message);
        System.out.println(response);
    }

    @Autowired
    private AiAssistant aiAssistant;

    @Test
    public void tes3() {
        String message = "你是谁";
        ChatResponse chat = qwenChatModel.chat(UserMessage.userMessage(message));
        System.out.println("chatresponse:" + chat);
        System.out.println("chat:" + chat.aiMessage());
    }

    @Test
    public void test4() {
        String message = "你是谁，你能做什么";
        String chat = aiAssistant.chat(message);
        System.out.println("chat:" + chat);
    }

    @Test
    public void test5() {
        AiAssistant aiAssistant1 = AiServices.create(AiAssistant.class, openAiChatModel);
        String a = aiAssistant1.chat("你是谁");
        System.out.println("你是谁:" + a);
    }

    @Test
    public void test6() {
        OpenAiChatModel build = OpenAiChatModel.builder()
                .baseUrl("https://api.deepseek.com/v1")
                .modelName("deepseek-chat")
                .apiKey("${DEEP_SEEK_API_KEY}")
                .timeout(Duration.ofSeconds(120))
                .temperature(0.7)
                .maxTokens(1024)
                .maxRetries(3)
                .logResponses(true)
                .logRequests(true)
                .build();
        ChatResponse answer = build.chat(UserMessage.userMessage("你是谁"));
    }

    @Test
    public void test7() {
        String a1 = aiAssistant.memoryChat("1", "我是熊猫");
        String a2 = aiAssistant.memoryChat("1", "我是谁");
        String a3 = aiAssistant.memoryChat("2", "我是谁");
        System.out.println("a1" + a1);
        System.out.println("===");
        System.out.println("a2" + a2);
        System.out.println("===");
        System.out.println("a3" + a3);
    }

    @Test
    public void test8(){
        System.out.println(aiAssistant.memoryChat("10", "你是谁，今天几号了"));
    }

    @Test
    public void test9(){
        String s = aiAssistant.promptChat(11, "你是谁，今天几号了");
        System.out.println(s);
    }


    @Test
    public void test10(){
        System.out.println(aiAssistant.promptChat2(12, "你是谁，今天几号了，1+1等于几"));
    }


    @Test
    public void test11(){
        System.out.println(aiAssistant.agentChat(99, "1+1等于多少，3290894的平方根是多少"));
    }
}
