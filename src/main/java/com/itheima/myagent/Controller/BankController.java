package com.itheima.myagent.Controller;

import com.itheima.myagent.Service.Bank;
import com.itheima.myagent.common.Response;
import com.itheima.myagent.modal.entity.QuestionBank;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bank")
public class BankController {

    private final Bank bankService;

    public BankController(Bank bankService) {
        this.bankService = bankService;
    }

    // 添加题目到题库
    @PostMapping("/add")
    public Response<?> addQuestionToBank(@RequestBody QuestionBank questionBank) {
        return bankService.addQuestionToBank(questionBank);
    }

    // 从题库删除题目
    @DeleteMapping("/remove/{id}")
    public Response<?> removeQuestionFromBank(@PathVariable Long id) {
        return bankService.removeQuestionFromBank(id);
    }

    // 更新题库中的题目信息
    @PutMapping("/update")
    public Response<?> updateQuestionInBank(@RequestBody QuestionBank questionBank) {
        return bankService.updateQuestionInBank(questionBank);
    }

    // 根据ID查询题库中的题目
    @GetMapping("/get/{id}")
    public Response<QuestionBank> getQuestionById(@PathVariable Long id) {
        return bankService.getQuestionById(id);
    }

    // 查询题库中的所有题目
    @GetMapping("/getAll")
    public Response<List<QuestionBank>> getAllQuestions() {
        return bankService.getAllQuestions();
    }

    // 根据用户ID查询题库中的题目
    @GetMapping("/getByUserId/{userId}")
    public Response<List<QuestionBank>> getQuestionsByUserId(@PathVariable Long userId) {
        return bankService.getQuestionsByUserId(userId);
    }
}