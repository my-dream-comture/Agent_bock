package com.itheima.myagent.Mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itheima.myagent.modal.entity.Question;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface QuestionMapper extends BaseMapper<Question> {
    List<Question> findByBankId(Long bankId);
}
