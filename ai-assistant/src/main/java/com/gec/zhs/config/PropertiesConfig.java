package com.gec.zhs.config;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-08-18
 * @description
 */
@Component
@Data
@ConfigurationProperties(prefix = "langchain4j.open-ai.chat-model")
public class PropertiesConfig {

    public String baseUrl;
}
