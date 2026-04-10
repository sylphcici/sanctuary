package com.sylph.sanctuary.controller.superAdmin;

import com.sylph.sanctuary.global.LoginSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class SuperHomeController {

    @RequestMapping("/super")
    public String index() {
        if (LoginSession.getCurrentUser().getType() != 1) {
            return "client/html/index";
        }
        return "super/index";
    }

    @RequestMapping("/console/console")
    public String console() {
        if (LoginSession.getCurrentUser().getType() != 1) {
            return "client/html/index";
        }
        return "super/console/console";
    }
}
