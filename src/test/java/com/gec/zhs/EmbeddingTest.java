package com.gec.zhs;

import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.output.Response;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-06-04
 * @description
 */
@SpringBootTest(classes = ChatApplication.class)
public class EmbeddingTest {

    @Autowired
    private EmbeddingModel embeddedModel;

    //向量大模型测试
    @Test
    public void test(){
        Response<Embedding> embeddingResponse = embeddedModel.embed("你好");
        System.out.println(embeddingResponse);
        System.out.println(embeddingResponse.content().vector().length);
    }

}
