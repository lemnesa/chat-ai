package com.gec.zhs;

import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.loader.FileSystemDocumentLoader;
import dev.langchain4j.data.document.parser.TextDocumentParser;
import dev.langchain4j.data.document.parser.apache.tika.ApacheTikaDocumentParser;
import dev.langchain4j.data.document.splitter.DocumentByParagraphSplitter;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.embedding.onnx.HuggingFaceTokenizer;
import dev.langchain4j.store.embedding.EmbeddingStoreIngestor;
import dev.langchain4j.store.embedding.IngestionResult;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.nio.file.FileSystems;
import java.nio.file.PathMatcher;
import java.util.List;

@SpringBootTest(classes = ChatApplication.class)
public class RAGTest {
    @Test
    public void testReadDocument() {
        //使用FileSystemDocumentLoader读取指定目录下的知识库文档
        //并使用默认的文档解析器TextDocumentParser对文档进行解析
        Document document = FileSystemDocumentLoader.loadDocument("D:\\学习-Java\\第五阶段\\java+ai\\knowledge\\测试.txt");
        String text = document.text();
        System.out.println(text);

        //加载全部文档
        List<Document> documents = FileSystemDocumentLoader.loadDocuments("D:\\学习-Java\\第五阶段\\java+ai\\knowledge", new TextDocumentParser());
        documents.forEach(t -> {
            System.out.println(t.metadata());
            System.out.println(t.text());
        });

        //加载.txt后缀的文档
        PathMatcher pathMatcher = FileSystems.getDefault().getPathMatcher("glob:*.txt");
        List<Document> documents1 = FileSystemDocumentLoader.loadDocuments("D:\\学习-Java\\第五阶段\\java+ai\\knowledge", pathMatcher, new TextDocumentParser());
        documents1.forEach(t -> {
            System.out.println(t.metadata());
            System.out.println(t.text());
        });
    }

    @Test
    public void testReadDocument2() {
        Document document = FileSystemDocumentLoader.loadDocument("D:\\学习-Java\\第五阶段\\java+ai\\knowledge\\科室信息.pdf", new ApacheTikaDocumentParser());
        System.out.println(document.metadata());
        System.out.println(document.text());

        //加载目录下的全部文件
        List<Document> documents = FileSystemDocumentLoader.loadDocuments("D:\\学习-Java\\第五阶段\\java+ai\\knowledge", new ApacheTikaDocumentParser());
        documents.forEach(t->{
            System.out.println(t.metadata());
            System.out.println(t.text());
        });

        //加载目录下全部的pdf文件
        PathMatcher pathMatcher = FileSystems.getDefault().getPathMatcher("glob:*.pdf");
        List<Document> documents1 = FileSystemDocumentLoader.loadDocuments("D:\\学习-Java\\第五阶段\\java+ai\\knowledge", pathMatcher, new ApacheTikaDocumentParser());
        documents1.forEach(t->{
            System.out.println(t.metadata());
            System.out.println(t.text());
        });
    }

    @Test
    public void embeddingTest(){
        Document document = FileSystemDocumentLoader.loadDocument("D:\\学习-Java\\第五阶段\\java+ai\\knowledge\\人工智能.md", new ApacheTikaDocumentParser());

        //内存级别的RAG，langchain4j默认rag级别
        InMemoryEmbeddingStore<TextSegment> InMemoryEmbeddingStore = new InMemoryEmbeddingStore<>();

        /**
         * ingest
         * 1.文档分割
         * 2.文档向量化
         * 3.文档和向量存入embeddingStore中
         */
        EmbeddingStoreIngestor.ingest(document, InMemoryEmbeddingStore);
        System.out.println(InMemoryEmbeddingStore);
    }

    @Test
    public void embeddingTest2(){
        //1.加载并解析文档
        Document document = FileSystemDocumentLoader.loadDocument("D:\\学习-Java\\第五阶段\\java+ai\\knowledge\\人工智能.md", new ApacheTikaDocumentParser());
        //2.创建内存级别的RAG
        InMemoryEmbeddingStore<TextSegment> textSegmentInMemoryEmbeddingStore = new InMemoryEmbeddingStore<>();
        //3.段落级别的文档分割器，按照token计算
        DocumentByParagraphSplitter documentByParagraphSplitter = new DocumentByParagraphSplitter(300, 30, new HuggingFaceTokenizer());
        //4.文档分割、向量化、存入embeddingStore中
        EmbeddingStoreIngestor.builder().embeddingStore(textSegmentInMemoryEmbeddingStore)
                .documentSplitter(documentByParagraphSplitter)
                .build()
                .ingest(document);

    }

}