package com.itheima.myagent.Security;

import com.alibaba.fastjson.JSON;
import com.itheima.myagent.common.Response;
import com.itheima.myagent.common.ResponseEnum;
import com.itheima.myagent.common.ThreadLocalContant;
import com.itheima.myagent.modal.entity.User;
import com.itheima.myagent.utils.JwtUtil;
import com.itheima.myagent.utils.ResponseUtil;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.NonNull;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.io.PrintWriter;

/**
 * JWT登录授权过滤器
 */

@Component
@Slf4j
    public class JwtAuthenticationTokenFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(@NonNull HttpServletRequest request, @NonNull HttpServletResponse response,
                                    @NonNull FilterChain chain) throws ServletException, IOException {
        String authorization = request.getHeader("token");
        response.setCharacterEncoding("utf-8");
        if (null == authorization){
            // 没有token
            chain.doFilter(request, response);
            return;
        }
        try{
            Jws<Claims> jwt = JwtUtil.parseClaim(authorization);
            String uid = (String) jwt.getPayload().get("sub");
            ThreadLocalContant.set(Long.valueOf(uid));
        }catch (Exception e){
            log.info("token解析失败:{}",e.getMessage());
            ResponseUtil.response(response, new Response<>(ResponseEnum.Error, e.getMessage()));

        }
        // 生成authentication权限认证
        User loginUser = new User();
        UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(loginUser,null,null);
        SecurityContextHolder.getContext().setAuthentication(authenticationToken);
        chain.doFilter(request, response);
    }

}