package com.itheima.myagent;

import com.alibaba.cloud.ai.dashscope.api.DashScopeApi;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class MyagentApplicationTests {

    @Autowired
    private ChatModel dashScopeChatModel;
    @Test
    void contextLoads() {
        System.out.println(dashScopeChatModel.call(new Prompt("你好")).getResult().getOutput().getText());
    }

}
