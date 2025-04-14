package com.gec.zhs.util;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import org.apache.ibatis.type.BaseTypeHandler;
import org.apache.ibatis.type.JdbcType;
import org.apache.ibatis.type.MappedTypes;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.MessageType;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.model.Media;

import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
/**
 * @author zhs
 * @version 1.0
 * @date 2025-04-13
 * @description 自定义转换，将Message列表转换为自定义JSON格式，并保存到数据库中
 */
@MappedTypes(List.class)
public class MessageListTypeHandler extends BaseTypeHandler<List<Message>> {

    @Override
    public void setNonNullParameter(PreparedStatement ps, int i, List<Message> parameter, JdbcType jdbcType) throws SQLException {
        // 将Message列表转换为自定义JSON格式
        List<Map<String, Object>> messageList = new ArrayList<>();
        for (Message message : parameter) {
            Map<String, Object> messageMap = Map.of(
                "type", message.getMessageType().getValue(),
                "content", message.getText(),
                "metadata", message.getMetadata()
            );
            messageList.add(messageMap);
        }
        String json = JSON.toJSONString(messageList);
        ps.setString(i, json);
    }

    @Override
    public List<Message> getNullableResult(ResultSet rs, String columnName) throws SQLException {
        String json = rs.getString(columnName);
        return parseJson(json);
    }

    @Override
    public List<Message> getNullableResult(ResultSet rs, int columnIndex) throws SQLException {
        String json = rs.getString(columnIndex);
        return parseJson(json);
    }

    @Override
    public List<Message> getNullableResult(CallableStatement cs, int columnIndex) throws SQLException {
        String json = cs.getString(columnIndex);
        return parseJson(json);
    }

    private List<Message> parseJson(String json) {
        if (json == null || json.isEmpty()) {
            return new ArrayList<>();
        }

        List<Map<String, Object>> messageList = JSON.parseObject(json, new TypeReference<List<Map<String, Object>>>() {});
        List<Message> messages = new ArrayList<>();

        for (Map<String, Object> messageMap : messageList) {
            String type = (String) messageMap.get("type");
            String content = (String) messageMap.get("content");
            Map<String, Object> metadata = (Map<String, Object>) messageMap.get("metadata");

            Message message;
            switch (type) {
                case "user":
                    message = new UserMessage(content, (List<Media>) metadata);
                    break;
                case "assistant":
                    message = new AssistantMessage(content, metadata);
                    break;
                case "system":
                    message = new SystemMessage(content);
                    break;
                default:
                    continue;
            }
            messages.add(message);
        }

        return messages;
    }
}