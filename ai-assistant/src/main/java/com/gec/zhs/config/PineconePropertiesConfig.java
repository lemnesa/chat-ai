package com.gec.zhs.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-08-29
 * @description
 */
@Component
@Data
@ConfigurationProperties(prefix = "pinecone")
public class PineconePropertiesConfig {

    private String apiKey;

    private String indexName;

    private String nameSpace;

    private Integer dimension;
}
