package com.itheima.myagent.Service.imp;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.myagent.Mapper.QuestionMapper;
import com.itheima.myagent.Service.QuestionService;
import com.itheima.myagent.common.Response;
import com.itheima.myagent.common.ResponseEnum;
import com.itheima.myagent.modal.dto.QuestionDTO;
import com.itheima.myagent.modal.entity.Question;
import com.itheima.myagent.modal.entity.QuestionBank;
import org.springframework.beans.BeanUtils;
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
    public Response<?> saveQuestion(QuestionDTO questionDTO) {
        Question question = new Question();
        BeanUtils.copyProperties(questionDTO, question);
        if(questionDTO.getBankId()==null)
        {
            throw new RuntimeException("请选择题库");
        }
        if(!save(question))
        {
            throw new RuntimeException("添加失败");
        }

        return new Response<>(ResponseEnum.SUCCESS);
    }



    @Override
    public Response<?> updateQuestion(Question question) {

        if(!updateById(question))
        {
            throw new RuntimeException("更新失败");
        }
        return new Response<>(ResponseEnum.SUCCESS);
    }

    @Override
    public Response<?> deleteById(Question question) {
        if(!removeById(question.getId()))
        {
            throw new RuntimeException("删除失败");
        }
        return new Response<>(ResponseEnum.SUCCESS);

    }
}
