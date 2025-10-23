package com.itheima.myagent.Security;

import com.alibaba.fastjson.JSON;
import com.itheima.myagent.common.Response;
import com.itheima.myagent.common.ResponseEnum;
import com.itheima.myagent.utils.ResponseUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.PrintWriter;

@Component
public class AuthenticationEntryPointImpl implements AuthenticationEntryPoint {
    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException) throws IOException, ServletException {
        ResponseUtil.response(response,new Response<>(ResponseEnum.NOT_LOGIN,null));
    }
}
