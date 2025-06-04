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

    @Autowired
    private EmbeddingModel embeddingModel;

    //pinecone云存储向量库配置
    @Bean
    public EmbeddingStore<TextSegment> embeddingStore() {
        return PineconeEmbeddingStore.builder()
                //使用系统变量设置好的
                .apiKey(System.getenv("PINECONE_API_KEY"))
                //远程向量库名称
                .index("chat-ai-index")
                //默认的向量库空间
                .nameSpace("__default__")
                .createIndex(PineconeServerlessIndexConfig.builder()
                        //指定索引部署在 AWS 云服务上。
                        .cloud("AWS")
                        //指定索引所在的 AWS 区域为 us-east-1。
                        .region("us-east-1")
                        //指定索引的向量维度，该维度与 embeddedModel 生成的向量维度相同
                        .dimension(embeddingModel.dimension())
                        .build())
                .build();
    }

    //RAG配置
    @Bean
    public ContentRetriever contentRetriever() {
        //1.加载并解析文件
        Document document = FileSystemDocumentLoader.loadDocument("D:\\学习-Java\\第五阶段\\java+ai\\knowledge\\口腔科.md", new ApacheTikaDocumentParser());
        Document document1 = FileSystemDocumentLoader.loadDocument("D:\\学习-Java\\第五阶段\\java+ai\\knowledge\\神经内科.md", new ApacheTikaDocumentParser());
        Document document2 = FileSystemDocumentLoader.loadDocument("D:\\学习-Java\\第五阶段\\java+ai\\knowledge\\医院信息.md", new ApacheTikaDocumentParser());
        Document document3 = FileSystemDocumentLoader.loadDocument("D:\\学习-Java\\第五阶段\\java+ai\\knowledge\\科室信息.md", new ApacheTikaDocumentParser());
        //2.创建向量库
        //EmbeddingStore<TextSegment> embeddingStore = new InMemoryEmbeddingStore<>();
        //使用远程向量库
        EmbeddingStore<TextSegment> embeddingStore = this.embeddingStore();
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
