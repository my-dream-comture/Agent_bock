package com.itheima.myagent.utils;

import com.alibaba.fastjson.JSON;
import com.itheima.myagent.common.Response;
import com.itheima.myagent.common.ResponseEnum;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

public class ResponseUtil {
    public static void response(HttpServletResponse response ,Response<?> responses) throws IOException {
        response.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=utf-8");
        try(PrintWriter writer = response.getWriter()) {
            writer.print(JSON.toJSONString(responses));
            writer.flush();
        }catch (Exception e1){
            e1.printStackTrace();
        }

    }
}
