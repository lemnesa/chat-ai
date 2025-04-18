package com.gec.zhs.repository;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.conditions.query.LambdaQueryChainWrapper;
import com.gec.zhs.entity.pojo.History;
import com.gec.zhs.service.HistoryService;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.stream.Collectors;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-04-14
 * @description
 */
public class InMySqlChatHistory implements ChatHistoryRepository{

    @Autowired
    private HistoryService historyService;

    private Integer userId = 1;

    @Override
    public void save(String type, String chatId) {
        //Integer userId = UserIdContextHolder.getUserId();
        History history = new History();
        history.setChatId(chatId);
        history.setType(type);
        history.setUid(userId);
        historyService.save(history);
    }

    @Override
    public List<String> getChatIds(String type) {
        //Integer userId = UserIdContextHolder.getUserId();
        LambdaQueryWrapper<History> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(History::getUid,userId).eq(History::getType,type);
        List<History> historyList = historyService.list(queryWrapper);
        List<String> chatIdList = historyList.stream().map(History::getChatId).collect(Collectors.toList());
        return chatIdList;
    }
}
