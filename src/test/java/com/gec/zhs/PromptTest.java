package com.gec.zhs;

import com.gec.zhs.assistance.Assistance4;
import com.gec.zhs.assistance.Assistance5;
import com.gec.zhs.assistance.Assistance6;
import dev.langchain4j.community.model.dashscope.QwenChatModel;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-06-02
 * @description langchain4j的prompt指令测试
 */
@SpringBootTest(classes = ChatApplication.class)
public class PromptTest {
    @Autowired
    private Assistance5 assistance5;

    @Autowired
    private Assistance4 assistance4;

    @Autowired
    private QwenChatModel qwenChatModel;

    @Test
    public void promptTest() {
        String answer = assistance5.chat(1, "我是谁");
        System.out.println(answer);
        String answer2 = assistance5.chat(1, "你是谁");
        System.out.println(answer2);
    }

    @Test
    public void promptTest2() {
        System.out.println(assistance5.chat(2, "今天几号了"));
    }


    @Test
    public void promptTest3() {
        System.out.println(assistance4.chat(4, "你是谁"));
    }

    @Test
    public void promptTest4() {
        System.out.println(assistance4.chat(4, "今天几号了"));
    }

    @Autowired
    private Assistance6 assistance6;

    @Test
    public void promptTest5() {
        System.out.println(assistance6.chat(7, "你是谁"));

    }
}
