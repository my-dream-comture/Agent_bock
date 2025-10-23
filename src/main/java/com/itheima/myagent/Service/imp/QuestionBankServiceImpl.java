package com.itheima.myagent.Service.imp;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itheima.myagent.Mapper.QuestionBankMapper;
import com.itheima.myagent.Service.QuestionBankService;
import com.itheima.myagent.modal.entity.QuestionBank;
import org.springframework.stereotype.Service;

@Service
public class QuestionBankServiceImpl extends ServiceImpl<QuestionBankMapper, QuestionBank> implements QuestionBankService {

}
