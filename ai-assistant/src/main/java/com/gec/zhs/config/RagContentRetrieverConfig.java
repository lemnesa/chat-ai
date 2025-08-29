package com.gec.zhs.config;

import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.rag.content.retriever.EmbeddingStoreContentRetriever;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;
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
public class RagContentRetrieverConfig {

    @Autowired
    private EmbeddingModel embeddedModel;

    @Autowired
    private EmbeddingStore embeddingStore;

    @Bean
    public ContentRetriever contentRetriever(){
        return EmbeddingStoreContentRetriever
                .builder()
                .embeddingStore(embeddingStore)
                .embeddingModel(embeddedModel)
                .maxResults(1)
                .minScore(0.7)
                .build();
    }

}
