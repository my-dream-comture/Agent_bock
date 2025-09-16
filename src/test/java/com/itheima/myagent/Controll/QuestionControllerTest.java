package com.itheima.myagent.Controll;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.itheima.myagent.Controller.QuestionController;
import com.itheima.myagent.Service.QuestionService;
import com.itheima.myagent.modal.entity.Question;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(QuestionController.class)
public class QuestionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Mock
    private QuestionService questionService;

    @InjectMocks
    private QuestionController questionController;

    @Autowired
    private ObjectMapper objectMapper;

    private Question sampleQuestion;

    @BeforeEach
    void setUp() {
        questionService = Mockito.mock(QuestionService.class);
        questionController = new QuestionController(questionService);
        sampleQuestion = new Question();
        sampleQuestion.setId(1L);
        sampleQuestion.setTitle("测试题目");
        sampleQuestion.setContent("测试内容");
        sampleQuestion.setAnswer("测试答案");
        sampleQuestion.setUserId("user1");
        sampleQuestion.setStatus("active");
    }

    @Test
    void findAll_shouldReturnListOfQuestions() throws Exception {
        List<Question> questions = Arrays.asList(sampleQuestion);
        when(questionService.findAll()).thenReturn(questions);

        mockMvc.perform(get("/questions"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));
    }

    @Test
    void findById_shouldReturnQuestion_whenQuestionExists() throws Exception {
        when(questionService.findById("1")).thenReturn(sampleQuestion);

        mockMvc.perform(get("/questions/1"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));
    }

    @Test
    void save_shouldCreateNewQuestion() throws Exception {
        when(questionService.saveQuestion(any(Question.class))).thenReturn(true);

        mockMvc.perform(post("/questions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(sampleQuestion)))
                .andExpect(status().isOk())
                .andExpect(content().string("true"));
    }

    @Test
    void update_shouldUpdateExistingQuestion() throws Exception {
        when(questionService.updateQuestion(anyString(), any(Question.class))).thenReturn(true);

        mockMvc.perform(put("/questions/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(sampleQuestion)))
                .andExpect(status().isOk())
                .andExpect(content().string("true"));
    }

    @Test
    void delete_shouldRemoveQuestion() throws Exception {
        when(questionService.deleteById("1")).thenReturn(true);

        mockMvc.perform(delete("/questions/1"))
                .andExpect(status().isOk())
                .andExpect(content().string("true"));
    }
}
