package com.gec.zhs;

import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.output.Response;
import dev.langchain4j.store.embedding.EmbeddingStore;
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

    @Autowired
    private EmbeddingStore embeddingStore;

    @Test
    public void embeddingTest(){
        TextSegment segment = TextSegment.from("pinecone远程向量库测试");
        Embedding content = embeddedModel.embed(segment).content();

        TextSegment  segment1 = TextSegment.from("RAG外挂向量库");
        Embedding content1 = embeddedModel.embed(segment1).content();

        embeddingStore.add(content,segment);
        embeddingStore.add(content1,  segment1);
    }


    @Test
    public void testAPIKEY(){
        System.out.println(System.getenv("PINECONE_API_KEY"));
    }
}
