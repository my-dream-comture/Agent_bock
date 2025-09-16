package com.itheima.myagent;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.itheima.myagent.Mapper")
public class MyagentApplication {

    public static void main(String[] args) {
        SpringApplication.run(MyagentApplication.class, args);
    }

}
