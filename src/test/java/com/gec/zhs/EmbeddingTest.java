package com.gec.zhs;

import dev.langchain4j.community.model.dashscope.QwenStreamingChatModel;
import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.loader.FileSystemDocumentLoader;
import dev.langchain4j.data.document.parser.apache.tika.ApacheTikaDocumentParser;
import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.output.Response;
import dev.langchain4j.store.embedding.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.w3c.dom.Text;

import java.util.Arrays;
import java.util.List;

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
        TextSegment segment = TextSegment.textSegment("你好");
        Embedding content = embeddedModel.embed(segment).content();
        embeddingStore.add(content, segment);
    }


    @Test
    public void testAPIKEY(){
        System.out.println(System.getenv("PINECONE_API_KEY"));
    }

    /**
     * pinecone相似度匹配
     */
    @Test
    public void embeddingSearch(){

        Embedding embedding = embeddedModel.embed("RAG").content();

        //创建向量搜索请求对象
        EmbeddingSearchRequest embeddingSearchRequest = EmbeddingSearchRequest.builder()
                .queryEmbedding(embedding)
                //最小得分，提高召回率
                .minScore(0.3)
                //匹配最相似的两条记录
                .maxResults(2)
                .build();

        //在pinecone向量库进行相似度匹配
        EmbeddingSearchResult<TextSegment> search = embeddingStore.search(embeddingSearchRequest);

        List<EmbeddingMatch<TextSegment>> matches = search.matches();
        matches.forEach(m->{
            System.out.println(m.score());
            System.out.println(m.embedded().text());
            System.out.println(m.embedding());
        });
    }


    @Test
    public void testRemove(){
        Embedding embedding = embeddedModel.embed("向量库").content();
        EmbeddingSearchRequest build = EmbeddingSearchRequest.builder()
                .maxResults(2)
                .minScore(0.6)
                .queryEmbedding(embedding)
                .build();

        EmbeddingSearchResult<TextSegment> search = embeddingStore.search(build);

        List<EmbeddingMatch<TextSegment>> matches = search.matches();
        matches.forEach(m->{
            System.out.println(m.embedding());
            System.out.println(m.embedded());
            System.out.println(m.score());
        });
    }

    @Autowired
    private QwenStreamingChatModel qwenStreamingChatModel;

    @Test
    public void testChat(){
        System.out.println(qwenStreamingChatModel);
    }

    @Test
    public void RAGInit(){
        Document document = FileSystemDocumentLoader.loadDocument("D:\\学习-Java\\第五阶段\\java+ai\\knowledge\\口腔科.md", new ApacheTikaDocumentParser());
        Document document1 = FileSystemDocumentLoader.loadDocument("D:\\学习-Java\\第五阶段\\java+ai\\knowledge\\神经内科.md", new ApacheTikaDocumentParser());
        Document document2 = FileSystemDocumentLoader.loadDocument("D:\\学习-Java\\第五阶段\\java+ai\\knowledge\\医院信息.md", new ApacheTikaDocumentParser());
        Document document3 = FileSystemDocumentLoader.loadDocument("D:\\学习-Java\\第五阶段\\java+ai\\knowledge\\科室信息.md", new ApacheTikaDocumentParser());

        List<Document> documents = Arrays.asList(document, document1, document2, document3);

        EmbeddingStoreIngestor.builder()
                .embeddingStore(embeddingStore)
                .embeddingModel(embeddedModel)
                .build()
                .ingest(documents);
    }

}
