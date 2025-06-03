package com.gec.zhs.entity.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-06-02
 * @description
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Document("agent_chat_messages")
public class AgentChatMessages {

    private Long memoryId;

    private String message;
}
