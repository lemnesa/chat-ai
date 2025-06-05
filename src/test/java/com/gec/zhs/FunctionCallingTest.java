package com.gec.zhs;

import com.gec.zhs.assistance.Agent;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import reactor.core.publisher.Flux;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-06-02
 * @description
 */
@SpringBootTest(classes = ChatApplication.class)
public class FunctionCallingTest {

    @Autowired
    private Agent agent;

    @Test
    public void functionCallingTest(){
        Flux<String> answer = agent.chat(10L, "请计算1 + 2，114514的平方根是多少？");
        System.out.println(answer);
    }
}
