package com.itheima.myagent.modal.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;
@Data
@TableName("Chat")
public class Chat {
    private Long id;
    private String conversationId;
    private Date createTime;
    private String className;
    private String message;
}
