package com.gec.zhs;

import com.gec.zhs.assistance.Assistance;
import com.gec.zhs.assistance.Assistance2;
import dev.langchain4j.community.model.dashscope.QwenChatModel;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.spring.AiService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-06-01
 * @description
 */
@SpringBootTest(classes = ChatApplication.class)
public class AiServiceTest {

    @Autowired
    private QwenChatModel qwenChatModel;

    @Test
    public void AiServiceTest() {
        Assistance assistance = AiServices.create(Assistance.class, qwenChatModel);
        String answer = assistance.chat("你是谁");
        System.out.println(answer);
    }

    @Autowired
    private Assistance2 assistance2;

    @Test
    public void AiServiceTest2() {
        String answer = assistance2.chat("你是谁");
        System.out.println(answer);
    }
}
