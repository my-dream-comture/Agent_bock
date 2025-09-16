package com.itheima.myagent.ChatMemory;

import org.junit.jupiter.api.Test;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
class mysqlChatMemoryTest {
    private final ChatMemory mysqlChatMemory;

    @Autowired
    mysqlChatMemoryTest(ChatMemory mysqlChatMemory) {
        this.mysqlChatMemory = mysqlChatMemory;
    }

    @Test
    void get() {
        List<Message> messageList = mysqlChatMemory.get("e095c44c-4aac-4e2c-b953-e95413ee53c0", 10);
        System.out.println(messageList);
    }
}