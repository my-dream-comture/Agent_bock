package com.itheima.myagent.Service;

import com.itheima.myagent.common.Response;
import com.itheima.myagent.modal.dto.QuestionDTO;
import com.itheima.myagent.modal.entity.Question;

import java.util.List;

public interface QuestionService  {
    // 查询所有题目
    List<Question> findAll();

    // 根据ID查询题目
    Question findById(String id);

    // 添加题目
    Response<?> saveQuestion(QuestionDTO questionDTO);

    // 更新题目
    Response<?> updateQuestion(Question question);

    // 删除题目
    Response<?> deleteById(Question question);
}
