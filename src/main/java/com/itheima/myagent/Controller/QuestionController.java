package com.itheima.myagent.Controller;

import com.itheima.myagent.Service.QuestionService;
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
    @GetMapping
    public List<Question> findAll() {
        return questionService.findAll();
    }

    // 根据ID查询题目
    @GetMapping("/{id}")
    public Question findById(@PathVariable String id) {
        return questionService.findById(id);
    }

    // 添加题目
    @PostMapping
    public boolean save(@RequestBody Question question) {
        return questionService.saveQuestion(question);
    }

    // 更新题目
    @PutMapping("/{id}")
    public boolean update(@PathVariable String id, @RequestBody Question question) {
        return questionService.updateQuestion(id, question);
    }

    // 删除题目
    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable String id) {
        return questionService.deleteById(id);
    }
}
