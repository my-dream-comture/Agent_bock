package com.itheima.myagent.Controller;

import com.itheima.myagent.annotation.Accessannotation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/hello")
public class HelloController {
    @PostMapping("/hello")
    @ResponseBody
    public String hello(){
        return "hello";
    }
}
