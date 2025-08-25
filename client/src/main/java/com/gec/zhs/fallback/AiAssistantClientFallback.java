package com.gec.zhs.fallback;

import com.gec.zhs.client.AiAssistantClient;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-08-25
 * @description
 */
@Component
public class AiAssistantClientFallback implements FallbackFactory<AiAssistantClient> {
    @Override
    public AiAssistantClient create(Throwable cause) {
        return new AiAssistantClient() {

        };
    }
}
