package com.itheima.myagent.modal.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
@TableName("User")
public class User implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    private Long id;
    private String userName;
    private String password;
    private String createTime;
    private String updateTime;
    private String phone;

}
