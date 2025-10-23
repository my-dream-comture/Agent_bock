package com.itheima.myagent.Service.imp;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.myagent.Mapper.QuestionMapper;
import com.itheima.myagent.Service.QuestionBankService;
import com.itheima.myagent.Service.QuestionService;
import com.itheima.myagent.common.Response;
import com.itheima.myagent.common.ResponseEnum;
import com.itheima.myagent.modal.dto.QuestionDTO;
import com.itheima.myagent.modal.entity.Question;
import com.itheima.myagent.modal.entity.QuestionBank;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class QuestionServiceImp extends ServiceImpl<QuestionMapper, Question> implements QuestionService {

    private final QuestionMapper questionMapper;

    private final QuestionBankService questionBankService;


    public QuestionServiceImp(QuestionMapper questionMapper, QuestionBankService questionBankService) {
        this.questionMapper = questionMapper;
        this.questionBankService = questionBankService;
    }

    @Override
    public Response<List<Question>> findByBankId(Long bankId) {
        List<Question> questionList = questionMapper.findByBankId(bankId);
        return new Response<List<Question>>(ResponseEnum.SUCCESS, questionList);
    }

    @Override
    public Response<Question> findById(String id) {
        return new Response<Question>(ResponseEnum.SUCCESS,getById(id));
    }

    @Override
    @Transactional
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
        QuestionBank questionBank = new QuestionBank();
        questionBank.setQuestionId(question.getId());
        questionBank.setBankId(questionDTO.getBankId());
        questionBank.setCreateTime(question.getCreateTime());
        questionBank.setUpdateTime(question.getUpdateTime());
        questionBankService.save(questionBank);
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
