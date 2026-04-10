package com.sylph.sanctuary.controller.login;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.sylph.sanctuary.global.LoginSession;
import com.sylph.sanctuary.global.MailService;
import com.sylph.sanctuary.model.User;
import com.sylph.sanctuary.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.util.DigestUtils;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

@Controller
public class MailController {
    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private MailService mailService;

    @Autowired
    private UserService userService;

    @RequestMapping("/getCheckCode")
    @ResponseBody
    public String getCheckCode(String email){
        String checkCode = String.valueOf(new Random().nextInt(899999) + 100000);
        String message = "您的注册验证码为："+checkCode;
        logger.info(message);
        try {
            mailService.sendSimpleMail(email, "注册验证码", message);
        }catch (Exception e){
            return "";
        }
        return checkCode;
    }

    @RequestMapping("/check_mail")
    @ResponseBody
    public String checkMail(@RequestBody JSONObject json){
        String r = "no";
        JSONObject data = JSON.parseObject(json.toJSONString());
        String username = data.getString("username");
        String email = data.getString("email");
        String password = data.getString("password");
        String password1 = data.getString("password1");

        User u = userService.selectByUserName(username);
        if (u != null) {
            //检验是否为账号绑定的邮箱
            if(!u.getEmail().equals(email)){
                r = "noEmail";
                return r;
            }
            //校验两次输入的密码是否匹配
            if (!password.equals(password1)) {
                r = "noEqual";
                return r;
            }
            //更新数据库密码
            User user = new User();
            user.setId(u.getId());
            user.setUsername(u.getUsername());
            user.setPassword(DigestUtils.md5DigestAsHex(password.getBytes()));
            user.setAddress(u.getAddress());
            user.setEmail(u.getEmail());
            user.setPhone(u.getPhone());
            user.setType(u.getType());
            user.setTypeName(u.getTypeName());
            user.setName(u.getName());
            if (userService.updateById(user) > 0) {
                r = "ok";
                return r;
            }
        }
        logger.info(username);
        return r;
    }
}
