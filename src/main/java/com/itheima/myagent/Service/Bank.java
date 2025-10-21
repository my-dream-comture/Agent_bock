package com.itheima.myagent.Service;

import com.itheima.myagent.common.Response;
import com.itheima.myagent.modal.entity.QuestionBank;

import java.util.List;

public interface Bank {
    // 添加题目到题库
    Response<?> addQuestionToBank(QuestionBank questionBank);
    
    // 从题库删除题目
    Response<?> removeQuestionFromBank(Long id);
    
    // 更新题库中的题目信息
    Response<?> updateQuestionInBank(QuestionBank questionBank);
    
    // 根据ID查询题库中的题目
    Response<QuestionBank> getQuestionById(Long id);
    
    // 查询题库中的所有题目
    Response<List<QuestionBank>> getAllQuestions();
    
    // 根据用户ID查询题库中的题目
    Response<List<QuestionBank>> getQuestionsByUserId(Long userId);
}