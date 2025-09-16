package com.itheima.myagent.AppLocal;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class LoveAppTest {
    @Autowired
    private LoveApp loveApp;
    @Test
    void doChat() {
        System.out.println(loveApp.doChat("今天天气不错", "1"));

    }

    @Test
    void doChatWithReport() {
        System.out.println(loveApp.doChatWithReport("该如何观察与调整呢", "d2995601-10d8-4af9-8fea-dca9b12357b5").chatResponse().getResult().getOutput());
    }
}