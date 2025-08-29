package com.gec.zhs;

import dev.langchain4j.community.data.document.graph.GraphDocument;
import dev.langchain4j.community.data.document.graph.GraphEdge;
import dev.langchain4j.community.data.document.graph.GraphNode;
import dev.langchain4j.community.data.document.transformer.graph.GraphTransformer;
import dev.langchain4j.community.data.document.transformer.graph.LLMGraphTransformer;
import dev.langchain4j.community.model.dashscope.QwenChatModel;
import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.DocumentTransformer;
import dev.langchain4j.data.document.loader.FileSystemDocumentLoader;
import dev.langchain4j.data.document.parser.TextDocumentParser;
import dev.langchain4j.data.document.parser.apache.tika.ApacheTikaDocumentParser;
import dev.langchain4j.data.document.splitter.DocumentByParagraphSplitter;
import dev.langchain4j.data.document.transformer.jsoup.HtmlToTextDocumentTransformer;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.store.embedding.EmbeddingStore;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.PathMatcher;
import java.util.List;
import java.util.Set;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-08-29
 * @description
 */
@SpringBootTest(classes = AiAssistantApplication.class)
public class RagTest {

    @Test
    public void test() {
        Document document = FileSystemDocumentLoader.loadDocument("D:\\资料\\knowledge\\文生图.txt");
        System.out.println(document.text());
        System.out.println(document.metadata());
        System.out.println("===");
        TextSegment segment = document.toTextSegment();
        System.out.println(segment.text());
        System.out.println(segment.metadata());
        System.out.println("===");
    }

    @Test
    public void test2() {
        List<Document> documents = FileSystemDocumentLoader.loadDocuments("D:\\资料\\knowledge");
        System.out.println(documents.size());
//        documents.stream().forEach(t->{
//            System.out.println(t.text());
//            System.out.println(t.metadata());
//            System.out.println("===");
//            TextSegment segment = t.toTextSegment();
//            System.out.println(segment.text());
//            System.out.println(segment.metadata());
//            System.out.println("===");
//        });
    }

    @Test
    public void test3() {
        List<Document> documents = FileSystemDocumentLoader.loadDocumentsRecursively("D:\\资料\\knowledge");
        System.out.println(documents.size());
    }

    @Test
    public void test4() {
        PathMatcher pathMatcher = FileSystems.getDefault().getPathMatcher("glob:*.txt");
        List<Document> documents = FileSystemDocumentLoader.loadDocuments("D:\\资料\\knowledge", pathMatcher, new TextDocumentParser());
        System.out.println(documents.size());
    }

    @Test
    public void test5() {
        Document document = FileSystemDocumentLoader.loadDocument("D:\\资料\\knowledge\\医院信息.pdf", new ApacheTikaDocumentParser());
        System.out.println(document.text());
        System.out.println(document.metadata());
        System.out.println("===");
        TextSegment segment = document.toTextSegment();
        System.out.println(segment.text());
        System.out.println(segment.metadata());
        System.out.println("===");
        DocumentTransformer documentTransformer = new HtmlToTextDocumentTransformer();
        Document transform = documentTransformer.transform(document);
        System.out.println(transform.text());
        System.out.println(transform.metadata());
    }


    @Autowired
    private QwenChatModel qwenChatModel;

    @Test
    public void test6() {

        LLMGraphTransformer llmGraphTransformer = LLMGraphTransformer.builder().model(qwenChatModel)
                .examples("")
                .build();
//
        Document document = FileSystemDocumentLoader.loadDocument("D:\\资料\\knowledge\\测试.txt", new ApacheTikaDocumentParser());
        //Document document = Document.from("Barack Obama was born in Hawaii and served as the 44th President of the United States.");
        GraphDocument transform = llmGraphTransformer.transform(document);
        Set<GraphNode> nodes = transform.nodes();
        Set<GraphEdge> relationships = transform.relationships();
        Document source = transform.source();
        System.out.println(nodes);
        System.out.println("===");
        System.out.println(relationships);
        System.out.println("===");
        System.out.println(source.getClass());
    }



}
