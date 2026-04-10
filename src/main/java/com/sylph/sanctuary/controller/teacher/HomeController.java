package com.sylph.sanctuary.controller.teacher;

import com.sylph.sanctuary.global.LoginSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeController {

    @RequestMapping("/teacher")
    public String index() {
        if (LoginSession.getCurrentUser().getType() != 2) {
            return "client/html/index";
        }
        return "admin/index";
    }

    @RequestMapping("/home/console")
    public String console() {
        if (LoginSession.getCurrentUser().getType() != 2) {
            return "client/html/index";
        }
        return "admin/home/console";
    }
}
