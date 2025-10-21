package com.itheima.myagent.Service;

import com.itheima.myagent.common.Response;
import com.itheima.myagent.modal.entity.Bank;
import com.itheima.myagent.modal.entity.QuestionBank;

import java.util.List;

public interface BankService {
    // 添加题目到题库
    Response<?> addQuestionToBank(Bank bank);
    
    // 从题库删除题目
    Response<?> removeQuestionFromBank(Long id);
    
    // 更新题库中的题目信息
    Response<?> updateQuestionInBank(Bank questionBank);
    
    // 根据ID查询题库中的题目
    Response<Bank> getQuestionById(Long id);
    
    // 查询题库中的所有题目
    Response<List<Bank>> getAllQuestions();
    
    // 根据用户ID查询题库中的题目
    Response<List<Bank>> getQuestionsByUserId(Long userId);
}