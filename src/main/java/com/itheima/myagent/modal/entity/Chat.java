package com.itheima.myagent.modal.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;

@Data
@TableName("Chat")
public class Chat implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    private Long id;
    private String conversationId;
    private Date createTime;
    private String className;
    private String message;
}
