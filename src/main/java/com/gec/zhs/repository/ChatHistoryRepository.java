package com.gec.zhs.repository;

import java.util.List;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-04-14
 * @description
 */
public interface ChatHistoryRepository {

    /**
     * 保存会话记录
     * @param
     * @param chatId 会话ID
     */
    void save(String type, String chatId);

    /**
     * 获取会话ID列表
     * @param
     * @return 会话ID列表
     */
    List<String> getChatIds(String type);
    
}
