package com.gec.zhs;

import com.gec.zhs.entity.pojo.ChatMessages;
import com.mongodb.client.result.DeleteResult;
import com.mongodb.client.result.UpdateResult;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-06-02
 * @description
 */
@SpringBootTest(classes = ChatApplication.class)
public class MongoDBTest {

    @Autowired
    private MongoTemplate mongoTemplate;

    @Test
    public void test(){
        ChatMessages chatMessages = new ChatMessages();
        chatMessages.setContent("聊天记忆体");
        ChatMessages insert = mongoTemplate.insert(chatMessages);
        System.out.println(insert.getMessageId());

    }

    @Test
    public void test1(){
        ChatMessages chatMessages = mongoTemplate.findById("683d634a01a76e38f13633f2", ChatMessages.class);
        System.out.println(chatMessages);
    }

    @Test
    public void test2(){
        Criteria criteria = Criteria.where("_id").is("683d634a01a76e38f13633f2");
        Query query = new Query(criteria);
        Update update = new Update();
        update.set("content", "mongodb测试");
        UpdateResult upsert = mongoTemplate.upsert(query, update, ChatMessages.class);
        System.out.println(upsert.getUpsertedId());
    }

    @Test
    public void test3(){
        Criteria criteria = Criteria.where("_id").is("683d634a01a76e38f13633f2");
        Query query = new Query(criteria);
        DeleteResult remove = mongoTemplate.remove(query, ChatMessages.class);
        System.out.println(remove.getDeletedCount());
    }
}
