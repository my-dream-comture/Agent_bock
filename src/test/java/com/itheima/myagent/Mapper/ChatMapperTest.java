package com.itheima.myagent.Mapper;

import com.itheima.myagent.modal.entity.Chat;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Date;

@SpringBootTest
class ChatMapperTest {
    private final ChatMapper chatMapper;

    @Autowired
    ChatMapperTest(ChatMapper chatMapper) {
        this.chatMapper = chatMapper;
    }

    @Test
    void add(){
        Chat chat = new Chat();
        chat.setId(12213L);
        chat.setCreateTime(new Date());
        chat.setConversationId("123");
        chat.setClassName("com.itheima.myagent.entity.Chat");
        chatMapper.insert(chat);

    }
}