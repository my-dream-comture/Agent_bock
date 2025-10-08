package com.itheima.myagent.Service.imp;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.myagent.Mapper.QuestionMapper;
import com.itheima.myagent.Service.QuestionService;
import com.itheima.myagent.modal.entity.Question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionServiceImp extends ServiceImpl<QuestionMapper, Question> implements QuestionService {

    private final QuestionMapper questionMapper;


    public QuestionServiceImp(QuestionMapper questionMapper) {
        this.questionMapper = questionMapper;
    }

    @Override
    public List<Question> findAll() {
        return list();
    }

    @Override
    public Question findById(String id) {
        return getById(id);
    }

    @Override
    public boolean saveQuestion(Question question) {
        return save(question);
    }



    @Override
    public boolean updateQuestion(Long id, Question question) {
        question.setId(id);
        return updateById(question);
    }

    @Override
    public boolean deleteById(String id) {
        return removeById(id);
    }
}
