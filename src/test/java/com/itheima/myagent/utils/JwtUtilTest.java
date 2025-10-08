package com.itheima.myagent.utils;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
class JwtUtilTest {

    @Test
    void createToken() {
        String token = JwtUtil.createToken("admin");
        System.out.println(token);
    }
}