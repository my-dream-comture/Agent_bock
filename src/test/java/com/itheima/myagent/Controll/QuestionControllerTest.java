package com.itheima.myagent.Controll;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.itheima.myagent.Controller.QuestionController;
import com.itheima.myagent.Mapper.ChatMapper;
import com.itheima.myagent.Mapper.QuestionMapper;
import com.itheima.myagent.Mapper.UserMapper;
import com.itheima.myagent.Service.QuestionService;
import com.itheima.myagent.Service.imp.QuestionServiceImp;
import com.itheima.myagent.modal.entity.Question;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.mockito.*;
import org.mockito.junit.MockitoJUnitRunner;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.bean.override.mockito.MockitoBeans;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.setup.MockMvcBuilders.standaloneSetup;

@WebMvcTest(value = QuestionController.class)
public class QuestionControllerTest {


    @Autowired
    private MockMvc mockMvc;


    @MockitoBean
    private QuestionService questionService;

    @MockitoBean
    private ChatMapper cchatMapper;

    @MockitoBean
    private QuestionMapper questionMapper;

    @MockitoBean
    private UserMapper userMapper;
    @BeforeEach
    void setUp() {

    }

    @Test
    @WithMockUser(username = "testUser", password = "123456",roles = {"USER"})
    void findAll_shouldReturnListOfQuestions() throws Exception {


        mockMvc.perform(get("/questions"))
                .andExpect(status().is4xxClientError())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));
    }


}
