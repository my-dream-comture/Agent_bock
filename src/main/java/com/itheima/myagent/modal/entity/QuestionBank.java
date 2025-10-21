package com.itheima.myagent.modal.entity;

import com.itheima.myagent.modal.dto.QuestionDTO;
import lombok.Data;

@Data
public class QuestionBank {
    private Long id;
    private Long userId;
    private Long questionId;
    private Long BankId;
    private String createTime;
    private String updateTime;


}
