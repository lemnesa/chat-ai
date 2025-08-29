package com.gec.zhs;

import com.alibaba.dashscope.tokenizers.QwenTokenizer;
import com.gec.zhs.AiAssistantApplication;
import dev.langchain4j.community.model.dashscope.QwenTokenCountEstimator;
import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.DocumentSplitter;
import dev.langchain4j.data.document.loader.FileSystemDocumentLoader;
import dev.langchain4j.data.document.parser.apache.tika.ApacheTikaDocumentParser;
import dev.langchain4j.data.document.splitter.DocumentByParagraphSplitter;
import dev.langchain4j.data.document.splitter.DocumentSplitters;
import dev.langchain4j.data.document.transformer.jsoup.HtmlToTextDocumentTransformer;
import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.embedding.onnx.HuggingFaceTokenCountEstimator;
import dev.langchain4j.model.output.FinishReason;
import dev.langchain4j.model.output.Response;
import dev.langchain4j.model.output.TokenUsage;
import dev.langchain4j.store.embedding.CosineSimilarity;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.EmbeddingStoreIngestor;
import dev.langchain4j.store.embedding.IngestionResult;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Map;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-08-29
 * @description
 */
@SpringBootTest(classes = AiAssistantApplication.class)
public class EasyRagTest {

    @Test
    public void test(){
        Document document = FileSystemDocumentLoader.loadDocument("D:\\资料\\knowledge\\测试.txt");


        InMemoryEmbeddingStore<TextSegment> textSegmentInMemoryEmbeddingStore = new InMemoryEmbeddingStore<>();

        IngestionResult ingest = EmbeddingStoreIngestor.ingest(document, textSegmentInMemoryEmbeddingStore);
        System.out.println(ingest.tokenUsage());
        System.out.println("===");
        System.out.println("ingest:"+ingest);
        System.out.println("textSegmentInMemoryEmbeddingStore:"+textSegmentInMemoryEmbeddingStore.serializeToJson());
        CosineSimilarity.between(null   ,null   );

    }

    @Autowired
    private EmbeddingModel embeddedModel;

    @Test
    public void test1(){
        Document document = FileSystemDocumentLoader.loadDocument("D:\\资料\\knowledge\\测试.txt",new ApacheTikaDocumentParser());
        Document document2 = FileSystemDocumentLoader.loadDocument("D:\\资料\\knowledge\\医院信息.pdf",new ApacheTikaDocumentParser());

        DocumentByParagraphSplitter documentByParagraphSplitter = new DocumentByParagraphSplitter(400, 50, new HuggingFaceTokenCountEstimator());

        List<TextSegment> split = documentByParagraphSplitter.split(document2);

        Response<List<Embedding>> listResponse = embeddedModel.embedAll(split);
        List<Embedding> content = listResponse.content();

        InMemoryEmbeddingStore<TextSegment> textSegmentInMemoryEmbeddingStore = new InMemoryEmbeddingStore<>();

        textSegmentInMemoryEmbeddingStore.addAll(content, split);
        System.out.println(textSegmentInMemoryEmbeddingStore.serializeToJson());


    }


    @Test
    public void test2(){
        Document document2 = FileSystemDocumentLoader.loadDocument("D:\\资料\\knowledge\\医院信息.pdf",new ApacheTikaDocumentParser());

        DocumentByParagraphSplitter documentByParagraphSplitter = new DocumentByParagraphSplitter(400, 50, new HuggingFaceTokenCountEstimator());

        List<TextSegment> split = documentByParagraphSplitter.split(document2);

        Embedding content = embeddedModel.embed(split.get(0)).content();
        System.out.println(content);
        System.out.println("==");
        Embedding content1 = embeddedModel.embed(split.get(1)).content();
        System.out.println(content1);
        System.out.println("==");
        int dimension = embeddedModel.dimension();
        System.out.println(dimension);
        System.out.println("===");
        double between = CosineSimilarity.between(content, content1);
        System.out.println(between);

    }

    @Test
    public void test3(){
        Response<Embedding> embedding = embeddedModel.embed("测试用的embedding");
        TokenUsage tokenUsage = embedding.tokenUsage();
        System.out.println(tokenUsage);
        System.out.println("==");
        FinishReason finishReason = embedding.finishReason();
        System.out.println(finishReason);
        System.out.println("==");
        Map<String, Object> metadata = embedding.metadata();
        System.out.println(metadata);
        System.out.println("==");
        Embedding content = embedding.content();
        int dimension = content.dimension();
        float[] vector = content.vector();
        List<Float> floats = content.vectorAsList();
        System.out.println(dimension);
        System.out.println("==");
        System.out.println(vector.toString());
        System.out.println("==");
        System.out.println(floats);
        System.out.println();
        System.out.println("==");
    }

    @Test
    public void test4(){
        DocumentSplitter recursive = DocumentSplitters.recursive(400, 50, new HuggingFaceTokenCountEstimator());
        InMemoryEmbeddingStore<TextSegment> textSegmentInMemoryEmbeddingStore = new InMemoryEmbeddingStore<>();
        IngestionResult ingest = EmbeddingStoreIngestor.builder()
                .documentSplitter(recursive)
                .embeddingModel(embeddedModel)
                .embeddingStore(textSegmentInMemoryEmbeddingStore)
                //.documentTransformer(new HtmlToTextDocumentTransformer())
                .documentTransformer(d->{
                    d.toTextSegment().text().replaceAll("\\s+", " ");
                    return d;
                })
                .textSegmentTransformer(t->{
                    t.text().trim();
                    t.metadata().put("段落", "测试");
                    return t;
                })
                .build()
                .ingest(FileSystemDocumentLoader.loadDocument("D:\\资料\\knowledge\\测试.txt"));
        System.out.println(ingest.tokenUsage());
        System.out.println("===");
        System.out.println(ingest.toString());
        System.out.println("===");
        InMemoryEmbeddingStore<TextSegment> textSegmentInMemoryEmbeddingStore2 = new InMemoryEmbeddingStore<>();
        System.out.println(textSegmentInMemoryEmbeddingStore.serializeToJson());
        System.out.println("===");
        System.out.println("text2:"+textSegmentInMemoryEmbeddingStore2.serializeToJson());

    }


    @Test
    public void test5(){
        String text = "测试用的";
        UserMessage from = UserMessage.from(text);
        HuggingFaceTokenCountEstimator huggingFaceTokenCountEstimator = new HuggingFaceTokenCountEstimator();
        int count = huggingFaceTokenCountEstimator.estimateTokenCountInMessage(from);
        System.out.println(count);
        int i = huggingFaceTokenCountEstimator.estimateTokenCountInText(text);
        System.out.println(i);

    }

    @Test
    public void test6(){
        String text = "测试用的";
        String text1 = "embedding";
        QwenTokenCountEstimator qwenTokenizer = new QwenTokenCountEstimator(System.getenv("DASH_SCOPE_API_KEY"), "qwen-plus");
        System.out.println(qwenTokenizer.estimateTokenCountInText(text1));
        System.out.println(qwenTokenizer.estimateTokenCountInText(text));
    }

    @Autowired
    private EmbeddingStore embeddingStore;
    @Test
    public void test7(){
        
    }


}
