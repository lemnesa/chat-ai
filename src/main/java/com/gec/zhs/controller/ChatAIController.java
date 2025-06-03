package com.gec.zhs.controller;

import com.gec.zhs.assistance.Agent;
import com.gec.zhs.entity.pojo.AgentChatMessages;
import com.gec.zhs.utils.Result;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-06-02
 * @description
 */
@Tag(name = "ChatAI智能体")
@RestController
@RequestMapping("/ChatAI")
public class ChatAIController {
    @Autowired
    private Agent agent;

    @PostMapping("/chat")
    public Result<String> chat(@RequestBody AgentChatMessages agentChatMessages){
        return Result.ok(agent.chat(agentChatMessages.getMemoryId(),agentChatMessages.getMessage()));
    }

}
