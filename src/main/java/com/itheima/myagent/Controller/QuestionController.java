package com.itheima.myagent.Controller;

import com.itheima.myagent.Service.QuestionService;
import com.itheima.myagent.common.Response;
import com.itheima.myagent.modal.dto.QuestionDTO;
import com.itheima.myagent.modal.entity.Question;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/questions")
public class QuestionController {

    private final QuestionService questionService;

    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    // 查询所有题目
    @PostMapping("/findByBankId/{bankId}")
    public Response<List<Question>> findByBankId(@PathVariable Long bankId) {
        return questionService.findByBankId(bankId);
    }

    // 根据ID查询题目
    @PostMapping("/findById/{id}")
    public Response<Question> findById(@PathVariable String id) {
        return questionService.findById(id);
    }

    // 添加题目
    @PostMapping("/save")
    public Response<?> save(@RequestBody QuestionDTO questionDTO) {
        return questionService.saveQuestion(questionDTO);
    }

    // 更新题目
    @PostMapping("/update")
    public Response<?> update( @RequestBody Question question) {
        return questionService.updateQuestion(question);
    }

    // 删除题目
    @PostMapping("/delete")
    public Response<?> delete(@RequestBody Question question) {
        return questionService.deleteById(question);
    }
}
