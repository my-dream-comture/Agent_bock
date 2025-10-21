package com.itheima.myagent.Service.imp;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.itheima.myagent.Mapper.BankMapper;
import com.itheima.myagent.Mapper.QuestionBankMapper;
import com.itheima.myagent.Service.BankService;
import com.itheima.myagent.common.Response;
import com.itheima.myagent.common.ResponseEnum;
import com.itheima.myagent.modal.entity.Bank;
import com.itheima.myagent.modal.entity.QuestionBank;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class BankServiceImpl implements BankService {
    
    private final BankMapper bankMapper;

    public BankServiceImpl(BankMapper bankMapper) {
        this.bankMapper = bankMapper;
    }

    @Override
    public Response<Boolean> addQuestionToBank(Bank bank) {

        // 插入题目到题库
        int result = bankMapper.insert(bank);
        if (result == 0) {
            throw new RuntimeException("插入失败");
        }
        return new Response<>(ResponseEnum.SUCCESS);
    }
    
    @Override
    public Response<?> removeQuestionFromBank(Long id) {

        // 根据ID删除题目
        int result = bankMapper.deleteById(id);
        if (result == 0) {
            throw new RuntimeException("题目不存在");
        }
        return new Response<>(ResponseEnum.SUCCESS);
    }
    
    @Override
    public Response<?> updateQuestionInBank(Bank questionBank) {

        // 更新题库中的题目信息
        int result = bankMapper.updateById(questionBank);
        if (result == 0) {
            throw new RuntimeException("题目不存在");
        }
        return new Response<>(ResponseEnum.SUCCESS);

    }
    
    @Override
    public Response<Bank> getQuestionById(Long id) {

        // 根据ID查询题库中的题目
        Bank questionBank = bankMapper.selectById(id);
        if (questionBank == null) {
            throw new RuntimeException("题目不存在");
        }
        return new Response<Bank>(ResponseEnum.SUCCESS, questionBank);

    }
    
    @Override
    public Response<List<Bank>> getAllQuestions() {

        // 查询题库中的所有题目
        List<Bank> banks = bankMapper.selectList(null);
        return new Response<List<Bank>>(ResponseEnum.SUCCESS, banks);

    }
    
    @Override
    public Response<List<Bank>> getQuestionsByUserId(Long userId) {

        // 根据用户ID查询题库中的题目
        QueryWrapper<Bank> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId);
        List<Bank> banks = bankMapper.selectList(queryWrapper);
        return new Response<>(ResponseEnum.SUCCESS, banks);

    }
}