package com.sylph.sanctuary.controller.student;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class StudentIndexController {
    @RequestMapping("/")
    public String clientIndex(){

        return "client/html/index";
    }
}
