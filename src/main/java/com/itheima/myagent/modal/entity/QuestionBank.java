package com.itheima.myagent.modal.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.itheima.myagent.modal.dto.QuestionDTO;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
@TableName("QuestionBank")
public class QuestionBank implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;
    private Long userId;
    private Long questionId;
    private Long BankId;
    private String createTime;
    private String updateTime;


}
