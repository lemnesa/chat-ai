package com.gec.zhs;

import com.gec.zhs.assistance.Assistance2;
import com.gec.zhs.assistance.Assistance3;
import com.gec.zhs.assistance.Assistance4;
import com.gec.zhs.assistance.Assistance5;
import dev.langchain4j.community.model.dashscope.QwenChatModel;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.service.AiServices;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-06-01
 * @description
 */
@SpringBootTest(classes = ChatApplication.class)
public class ChatMemoryTest {
    @Autowired
    private QwenChatModel qwenchatModel;

    @Test
    public void memoryTest(){
        MessageWindowChatMemory messageWindowChatMemory = MessageWindowChatMemory.withMaxMessages(20);
        Assistance2 build = AiServices.builder(Assistance2.class)
                .chatLanguageModel(qwenchatModel)
                .chatMemory(messageWindowChatMemory)
                .build();

        String answer =  build.chat("我是DxrentZhs");
        System.out.println(answer);

         answer = build.chat("我是谁");
        System.out.println(answer);
    }

    @Autowired
    private Assistance3 assistance3;



    @Test
    public void memoryTest1(){
        String a = assistance3.chat("我是DxrentZhs");
        System.out.println(a);
        String a2 = assistance3.chat("我是谁");
        System.out.println(a2);
    }

    @Autowired
    private Assistance4 assistance4;

    @Test
    public void  memoryTest2(){
        String a = assistance4.chat(1, "我是DxrentZhs");
        System.out.println(a);
        String a2 = assistance4.chat(1, "我是谁");
        System.out.println(a2);
        String a3 = assistance4.chat(3, "我是谁");
        System.out.println(a3);
    }

    @Autowired
    private Assistance5 assistance5;

    @Test
    public void memoryTest3() {
        System.out.println(assistance5.chat(1, "我是谁"));
    }
}
