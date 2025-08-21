package com.gec.zhs.entity.po;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-08-19
 * @description
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Document("chat_memory")
public class ChatMemoryDocument {
    @Id
    private Object id;

    private String messageId;

    private String message;

}
