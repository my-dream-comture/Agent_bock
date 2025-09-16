package com.itheima.myagent.Service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.myagent.modal.entity.Question;

import java.util.List;

public interface QuestionService extends IService<Question> {
    // 查询所有题目
    List<Question> findAll();

    // 根据ID查询题目
    Question findById(String id);

    // 添加题目
    boolean saveQuestion(Question question);

    // 更新题目
    boolean updateQuestion(String id, Question question);

    // 删除题目
    boolean deleteById(String id);
}
