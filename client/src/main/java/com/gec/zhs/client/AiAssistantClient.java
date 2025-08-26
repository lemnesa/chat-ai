package com.gec.zhs.client;

import com.gec.zhs.fallback.AiAssistantClientFallback;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-08-25
 * @description
 */
@Component
@FeignClient(name = "ai-assistant",fallbackFactory = AiAssistantClientFallback.class)
public interface AiAssistantClient {
}
