package com.gec.zhs.config;

import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.pinecone.PineconeEmbeddingStore;
import dev.langchain4j.store.embedding.pinecone.PineconeServerlessIndexConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-08-29
 * @description
 */
@Configuration
public class EmbeddingStoreConfig {


    @Autowired
    private PineconePropertiesConfig pineconePropertiesConfig;

    @Autowired
    private EmbeddingModel embeddingModel;

    @Bean
    public EmbeddingStore embeddingStore() {
        return PineconeEmbeddingStore.builder()
                .apiKey(pineconePropertiesConfig.getApiKey())
                .index(pineconePropertiesConfig.getIndexName())
                .nameSpace(pineconePropertiesConfig.getNameSpace())
                .createIndex(PineconeServerlessIndexConfig
                        .builder()
                        .dimension(embeddingModel.dimension())
                        .cloud("AWS")
                        .region("us-east-1")
                        .build())
                .build();

    }
}
