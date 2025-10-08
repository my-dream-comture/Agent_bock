package com.itheima.myagent.Service;

import com.itheima.myagent.common.Response;
import com.itheima.myagent.modal.dto.LoginDTO;
import com.itheima.myagent.modal.entity.User;

public interface UserService {
    Response<String> login(LoginDTO user);
}
