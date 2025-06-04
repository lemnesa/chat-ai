package com.gec.zhs.config;

import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.loader.FileSystemDocumentLoader;
import dev.langchain4j.data.document.parser.apache.tika.ApacheTikaDocumentParser;
import dev.langchain4j.data.document.splitter.DocumentByParagraphSplitter;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.embedding.onnx.HuggingFaceTokenizer;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.rag.content.retriever.EmbeddingStoreContentRetriever;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.EmbeddingStoreIngestor;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;
import dev.langchain4j.store.embedding.pinecone.PineconeEmbeddingStore;
import dev.langchain4j.store.embedding.pinecone.PineconeServerlessIndexConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-06-04
 * @description RAG向量库配置
 */
@Configuration
public class RAGConfig {


    //RAG配置
    @Bean(name = "contentRetriever")
    public ContentRetriever contentRetriever() {
        //1.加载并解析文件
        Document document = FileSystemDocumentLoader.loadDocument("D:\\学习-Java\\第五阶段\\java+ai\\knowledge\\口腔科.md", new ApacheTikaDocumentParser());
        Document document1 = FileSystemDocumentLoader.loadDocument("D:\\学习-Java\\第五阶段\\java+ai\\knowledge\\神经内科.md", new ApacheTikaDocumentParser());
        Document document2 = FileSystemDocumentLoader.loadDocument("D:\\学习-Java\\第五阶段\\java+ai\\knowledge\\医院信息.md", new ApacheTikaDocumentParser());
        Document document3 = FileSystemDocumentLoader.loadDocument("D:\\学习-Java\\第五阶段\\java+ai\\knowledge\\科室信息.md", new ApacheTikaDocumentParser());
        //2.创建向量库
        EmbeddingStore<TextSegment> embeddingStore = new InMemoryEmbeddingStore<>();

        //3.文档分割器
        DocumentByParagraphSplitter documentByParagraphSplitter = new DocumentByParagraphSplitter(300, 30, new HuggingFaceTokenizer());
        //4.向量化、文档分割
        EmbeddingStoreIngestor.builder()
                .embeddingStore(embeddingStore)
                .documentSplitter(documentByParagraphSplitter)
                .build()
                .ingest(document, document1, document2, document3);
        //5.从嵌入存储检索增强生成相关内容和信息
        return EmbeddingStoreContentRetriever.from(embeddingStore);
    }


}
