package com.gec.zhs.config;

import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.pinecone.PineconeEmbeddingStore;
import dev.langchain4j.store.embedding.pinecone.PineconeServerlessIndexConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-06-04
 * @description 远程向量库配置
 */
@Component
public class EmbeddingStoreConfig {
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
                .nameSpace("chat-ai-namespace")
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
}
