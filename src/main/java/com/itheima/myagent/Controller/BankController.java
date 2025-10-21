package com.itheima.myagent.Controller;

import com.itheima.myagent.Service.BankService;
import com.itheima.myagent.common.Response;
import com.itheima.myagent.modal.entity.Bank;
import com.itheima.myagent.modal.entity.QuestionBank;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bank")
public class BankController {

    private final BankService bankService;

    public BankController(BankService bankService) {
        this.bankService = bankService;
    }

    // 添加题目到题库
    @PostMapping("/save")
    public Response<?> saveQuestionToBank(@RequestBody Bank bank) {
        return bankService.addQuestionToBank(bank);
    }

    // 从题库删除题目
    @DeleteMapping("/remove/{id}")
    public Response<?> removeQuestionFromBank(@PathVariable Long id) {
        return bankService.removeQuestionFromBank(id);
    }

    // 更新题库中的题目信息
    @PutMapping("/update")
    public Response<?> updateQuestionInBank(@RequestBody Bank bank) {
        return bankService.updateQuestionInBank(bank);
    }

    // 根据ID查询题库中的题目
    @GetMapping("/get/{id}")
    public Response<Bank> getQuestionById(@PathVariable Long id) {
        return bankService.getQuestionById(id);
    }

    // 查询题库中的所有题目
    @GetMapping("/getAll")
    public Response<List<Bank>> getAllQuestions() {
        return bankService.getAllQuestions();
    }

    // 根据用户ID查询题库中的题目
    @GetMapping("/getByUserId/{userId}")
    public Response<List<Bank>> getQuestionsByUserId(@PathVariable Long userId) {
        return bankService.getQuestionsByUserId(userId);
    }
}