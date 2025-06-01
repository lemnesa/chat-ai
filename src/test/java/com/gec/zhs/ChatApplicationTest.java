package com.gec.zhs;

import dev.langchain4j.community.model.dashscope.QwenChatModel;
import dev.langchain4j.community.model.dashscope.WanxImageModel;
import dev.langchain4j.data.image.Image;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.model.output.Response;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.net.URI;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-06-01
 * @description 模型测试，日志级别换成info
 */
@SpringBootTest(classes = ChatApplication.class)
public class ChatApplicationTest {

    @Test
    public void test() {
        System.out.println("test");
    }

    @Test
    public void test1() {
        //初始化大模型
        OpenAiChatModel model = OpenAiChatModel.builder()
                .baseUrl("http://langchain4j.dev/demo/openai/v1")
                .apiKey("demo")
                .modelName("gpt-4o-mini")
                .build();
        String answer = model.chat("你好");
        System.out.println(answer);
    }

    @Autowired
    private  OpenAiChatModel openAiChatModel;

    @Test
    public void test2(){
        String answer = openAiChatModel.chat("你是谁");
        System.out.println(answer);
    }

    @Autowired
    private OllamaChatModel ollamaChatModel;

    @Test
    public void test3(){
        String answer = ollamaChatModel.chat("你是谁");
        System.out.println(answer);
    }

    @Autowired
    private QwenChatModel qwenChatModel;

    @Test
    public void test4(){
        String answer = qwenChatModel.chat("你是谁");
        System.out.println(answer);
    }

    @Test
    public void test5(){
        //图片模型测试
        WanxImageModel wanxImageModel = WanxImageModel.builder()
                .apiKey(System.getenv("ALI_API_KEY"))
                .modelName("wanx2.1-t2i-plus")
                .build();
        Response<Image> generate = wanxImageModel.generate("二次元风格，九尾风格的志喜屋梦子，萝莉形态");
        URI url = generate.content().url();
        System.out.println(url);
    }

}
