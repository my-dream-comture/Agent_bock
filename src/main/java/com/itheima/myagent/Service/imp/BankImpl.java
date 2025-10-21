package com.itheima.myagent.Service.imp;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.itheima.myagent.Mapper.QuestionBankMapper;
import com.itheima.myagent.Service.Bank;
import com.itheima.myagent.common.Response;
import com.itheima.myagent.common.ResponseEnum;
import com.itheima.myagent.modal.entity.QuestionBank;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class BankImpl implements Bank {
    
    private final QuestionBankMapper questionBankMapper;

    public BankImpl(QuestionBankMapper questionBankMapper) {
        this.questionBankMapper = questionBankMapper;
    }

    @Override
    public Response<Boolean> addQuestionToBank(QuestionBank questionBank) {

        // 插入题目到题库
        int result = questionBankMapper.insert(questionBank);
        if (result == 0) {
            throw new RuntimeException("插入失败");
        }
        return new Response<>(ResponseEnum.SUCCESS);
    }
    
    @Override
    public Response<?> removeQuestionFromBank(Long id) {

        // 根据ID删除题目
        int result = questionBankMapper.deleteById(id);
        if (result == 0) {
            throw new RuntimeException("题目不存在");
        }
        return new Response<>(ResponseEnum.SUCCESS);
    }
    
    @Override
    public Response<?> updateQuestionInBank(QuestionBank questionBank) {

        // 更新题库中的题目信息
        int result = questionBankMapper.updateById(questionBank);
        if (result == 0) {
            throw new RuntimeException("题目不存在");
        }
        return new Response<>(ResponseEnum.SUCCESS);

    }
    
    @Override
    public Response<QuestionBank> getQuestionById(Long id) {

        // 根据ID查询题库中的题目
        QuestionBank questionBank = questionBankMapper.selectById(id);
        if (questionBank == null) {
            throw new RuntimeException("题目不存在");
        }
        return new Response<>(ResponseEnum.SUCCESS, questionBank);

    }
    
    @Override
    public Response<List<QuestionBank>> getAllQuestions() {

        // 查询题库中的所有题目
        List<QuestionBank> questionBanks = questionBankMapper.selectList(null);
        return new Response<>(ResponseEnum.SUCCESS, questionBanks);

    }
    
    @Override
    public Response<List<QuestionBank>> getQuestionsByUserId(Long userId) {

        // 根据用户ID查询题库中的题目
        QueryWrapper<QuestionBank> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId);
        List<QuestionBank> questionBanks = questionBankMapper.selectList(queryWrapper);
        return new Response<>(ResponseEnum.SUCCESS, questionBanks);

    }
}