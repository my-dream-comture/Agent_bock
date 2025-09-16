package com.itheima.myagent.modal.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("User")
public class User {
    private Long id;
    private String userName;
    private String password;
    private String createTime;
    private String updateTime;
    private String phone;

}
