package com.itheima.myagent.modal.entity;

import lombok.Data;

@Data
public class Bank {
    private Long id;
    private Long userId;
    private String name;
    private String createTime;
    private String updateTime;
    private String description;
}
