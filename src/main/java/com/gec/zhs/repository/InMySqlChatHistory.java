package com.gec.zhs.repository;

import java.util.List;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-04-14
 * @description
 */
public class InMySqlChatHistory implements ChatHistoryRepository{
    @Override
    public void save(String type, String chatId) {

    }

    @Override
    public List<String> getChatIds(String type) {
        return null;
    }
}
