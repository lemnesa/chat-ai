package com.gec.zhs;

import com.gec.zhs.assistant.AiAssistant;
import dev.langchain4j.community.model.dashscope.QwenChatModel;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.model.openai.OpenAiChatModel;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-08-18
 * @description
 */
@SpringBootTest(classes = AiAssistantApplication.class )
public class AiAssistantApplicationTest {

    @Autowired
    private OpenAiChatModel openAiChatModel;
    @Autowired
    private QwenChatModel qwenChatModel;

    @Value("test")
    private String test;
    @Test
    public void test20(){
        System.out.println("test:"+test);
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
        System.out.println("chatresponse:"+chat);
        System.out.println("chat:"+chat.aiMessage());
    }

}
