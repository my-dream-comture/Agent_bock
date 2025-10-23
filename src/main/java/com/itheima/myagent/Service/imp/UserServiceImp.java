package com.itheima.myagent.Service.imp;

import com.itheima.myagent.Security.UserDetailImp;
import com.itheima.myagent.Service.UserService;
import com.itheima.myagent.common.Response;
import com.itheima.myagent.modal.dto.LoginDTO;
import com.itheima.myagent.modal.entity.User;
import com.itheima.myagent.utils.JwtUtil;
import com.itheima.myagent.utils.RedisUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class UserServiceImp implements UserService {

    private RedisUtil redisUtil;

    private final AuthenticationManager authenticationManager;


    public UserServiceImp(RedisUtil redisUtil, AuthenticationManager authenticationManager) {
        this.redisUtil = redisUtil;
        this.authenticationManager = authenticationManager;

    }


    @Override
    public Response<String> login(LoginDTO user) {
        UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword());
        Authentication authenticate = authenticationManager.authenticate(token);
        UserDetailImp principal = (UserDetailImp) authenticate.getPrincipal();

        String Jwt = JwtUtil.createToken(String.valueOf(principal.getUserId()));
        redisUtil.setCacheObject(user.getUsername(), Jwt, 60 * 1000, TimeUnit.MILLISECONDS);
        return new Response<String>(200, Jwt, "登录成功");
    }
}
