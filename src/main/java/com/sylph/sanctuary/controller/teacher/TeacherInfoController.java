package com.sylph.sanctuary.controller.teacher;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.github.pagehelper.PageInfo;
import com.sylph.sanctuary.global.LoginSession;
import com.sylph.sanctuary.global.ServerLayResult;
import com.sylph.sanctuary.model.Notice;
import com.sylph.sanctuary.model.User;
import com.sylph.sanctuary.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.util.DigestUtils;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.HashMap;
import java.util.Map;

@Controller
public class TeacherInfoController {

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private UserService userService;

    @RequestMapping("/updateTeacherView")
    public String updateTeacher() {
        if (LoginSession.getCurrentUser().getType()!=2) {
            return "client/html/index";
        }
        return "admin/system/teacherInfo";
    }

    @ResponseBody
    @RequestMapping("/admin/system/teacherInfo")
    public Map<String, Object> list() {
        Map<String, Object> dataMap = new HashMap<>();
        User u = userService.selectById(LoginSession.getCurrentUser().getId());
        dataMap.put("success", JSON.toJSON(u));
        return dataMap;
    }

    @ResponseBody
    @RequestMapping("/teacher/info/update")
    public Map<String, Object> updateInfo(@RequestBody User user) {
        Map<String, Object> dataMap = new HashMap<>();
        String password = user.getPassword();
        user.setPassword(DigestUtils.md5DigestAsHex(password.getBytes()));
        int update = userService.updateById(user);
        boolean isSuccess = false;
        if(update > 0){
            isSuccess = true;
        }
//        logger.info(user.getId()+"");
        dataMap.put("success", isSuccess);
        return dataMap;
    }
}
