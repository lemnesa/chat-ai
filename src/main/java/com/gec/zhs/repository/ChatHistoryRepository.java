package com.gec.zhs.repository;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-04-13
 * @description
 */
public interface ChatHistoryRepository {

    /**
     * 保存会话记录
     * @param type
     * @param chatId
     */
    void save(String type, String chatId);

    
}
