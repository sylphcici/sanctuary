package com.sylph.sanctuary.controller.superAdmin;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.sylph.sanctuary.global.LoginSession;
import com.sylph.sanctuary.model.User;
import com.sylph.sanctuary.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.util.DigestUtils;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.HashMap;
import java.util.Map;

@Controller
public class SuperPwdController {
    @Autowired
    private UserService userService;

    @RequestMapping("/updatePwdView")
    public String updatePwd() {
        if (LoginSession.getCurrentUser().getType() != 1) {
            return "client/html/index";
        }
        return "admin/system/pwdUpdate";
    }

    @ResponseBody
    @RequestMapping("/super/sysPwd/update")
    public Map<String, Object> updatePwd(@RequestBody JSONObject json) {
        Map<String, Object> dataMap = new HashMap<>();
        boolean isSuccess = false;
        JSONObject data = JSON.parseObject(json.toJSONString());
        String oldPassword = data.getString("oldPassword");
        String password = data.getString("password");
        String repassword = data.getString("repassword");

        User byUsername = userService.selectByUserName(LoginSession.getCurrentUser().getUsername());

        if (byUsername != null) {
            //校验旧密码是否正确
            if (!byUsername.getPassword().equals(DigestUtils.md5DigestAsHex(oldPassword.getBytes()))) {
                dataMap.put("scueess", isSuccess);
                return dataMap;
            }
            //校验两次输入的密码是否匹配
            if (!password.equals(repassword)) {
                dataMap.put("scueess", isSuccess);
                return dataMap;
            }
            //更新数据库密码
            User user = new User();
            user.setId(byUsername.getId());
            user.setUsername(byUsername.getUsername());
            user.setPassword(DigestUtils.md5DigestAsHex(password.getBytes()));
            user.setAddress(byUsername.getAddress());
            user.setEmail(byUsername.getEmail());
            user.setPhone(byUsername.getPhone());
            user.setType(byUsername.getType());
            user.setTypeName(byUsername.getTypeName());
            user.setName(byUsername.getName());
            if (userService.updateById(user) > 0) {
                isSuccess = true;
                dataMap.put("success", isSuccess);
                return dataMap;
            }
        }
        dataMap.put("success", isSuccess);
        return dataMap;
    }
}
