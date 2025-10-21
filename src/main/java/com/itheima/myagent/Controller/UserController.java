package com.itheima.myagent.Controller;

import com.itheima.myagent.Service.UserService;
import com.itheima.myagent.annotation.Accessannotation;
import com.itheima.myagent.common.Response;
import com.itheima.myagent.modal.dto.LoginDTO;
import com.itheima.myagent.modal.entity.User;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
@Slf4j
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * 登录
     * @param user
     * @return
     */
    @PostMapping("/login")
    @Accessannotation
    public Response<String> login(@RequestBody LoginDTO user){
        log.info("UserController: {}", user);
        return userService.login(user);

    }
}
