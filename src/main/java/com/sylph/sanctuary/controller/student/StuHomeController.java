package com.sylph.sanctuary.controller.student;

import com.sylph.sanctuary.global.LoginSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class StuHomeController {

    @RequestMapping("../")
    public String index() {
        if (LoginSession.getCurrentUser().getType() != 0) {
            return "client/html/index";
        }
        return "client/console";
    }

    @RequestMapping("/consoles/console")
    public String console() {
        if (LoginSession.getCurrentUser().getType() != 0) {
            return "client/html/index";
        }
        return "client/consoles/console";
    }
}
