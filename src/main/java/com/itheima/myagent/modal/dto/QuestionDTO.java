package com.itheima.myagent.modal.dto;

import lombok.Data;

@Data
public class QuestionDTO {
    private String title;
    private String content;
    private String answer;
    private String createTime;
    private String updateTime;
    private String userId;
    private String status;
    private String BankId;

}
