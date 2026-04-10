package com.sylph.sanctuary.controller.superAdmin;

import com.github.pagehelper.PageInfo;
import com.sylph.sanctuary.global.LoginSession;
import com.sylph.sanctuary.global.ServerLayResult;
import com.sylph.sanctuary.model.User;
import com.sylph.sanctuary.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.util.DigestUtils;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Controller
public class SuperUserController {
    @Autowired
    private UserService userService;

    @RequestMapping("/userUi")
    public String userUI() {
        if (LoginSession.getCurrentUser().getType() != 1) {
            return "client/html/index";
        }
        return "super/user/userList";
    }

    //用户列表+模糊查询
    @ResponseBody
    @RequestMapping("/super/user/usersList")
    public ServerLayResult userList(@RequestParam(value = "page", defaultValue = "1") Integer page,
                                    @RequestParam(value = "limit", defaultValue = "10") Integer limit,
                                    @RequestParam(value = "keyword", defaultValue = "") String keyword) {
        PageInfo pageInfo = userService.selectByUsername(keyword, page, limit);
        ServerLayResult result = new ServerLayResult(0, "", pageInfo.getTotal(), pageInfo.getList());
        return result;
    }

    //删除用户
    @ResponseBody
    @RequestMapping("/super/user/del")
    public Map<String, Object> del(@RequestParam("id") Integer id) {
        Map<String, Object> dataMap = new HashMap<>();
        Boolean isSuccess = false;
        if (id != null && id != 0) {
            int del = userService.deleteById(id);
            if (del > 0) {
                isSuccess = true;
                dataMap.put("success", isSuccess);
                return dataMap;
            }
        }
        dataMap.put("success", isSuccess);
        return dataMap;
    }

    //更新用户信息
    @ResponseBody
    @RequestMapping(value = "/super/user/update", method = RequestMethod.POST)
    public Map<String, Object> updateUser(@RequestBody User user) {
        Map<String, Object> dataMap = new HashMap<>();
        Boolean isSuccess = false;
        if (user != null) {
            //防止密码丢失
            User user1 = userService.selectById(user.getId());
            //再次封装进对象中
            if (user1 != null) {
                user.setPassword(user1.getPassword());
                //更新对象
                int update = userService.updateById(user);
                if (update > 0) {
                    isSuccess = true;
                    dataMap.put("success", isSuccess);
                    return dataMap;
                }
            }
        }
        dataMap.put("success", isSuccess);
        return dataMap;
    }

    //重置密码
    @ResponseBody
    @RequestMapping("/super/user/resetPwd")
    public Map<String, Object> restPwd(@RequestParam("id") Integer id) {
        Map<String, Object> dataMap = new HashMap<>();
        Boolean isSuccess = false;
        if (id != null && id > 0) {
            //根据id查询出用户
            User user = userService.selectById(id);
            //重置为默认密码，Spring工具类进行加密
            user.setPassword(DigestUtils.md5DigestAsHex("123456".getBytes()));
            //调用更新方法
            int restPwd = userService.updateById(user);
            if (restPwd > 0) {
                isSuccess = true;
                dataMap.put("success", isSuccess);
                return dataMap;
            }
        }
        dataMap.put("success", isSuccess);
        return dataMap;
    }

    //新增老师
    @RequestMapping("/userUiAdd")
    public String userAddUi() {
        if (LoginSession.getCurrentUser().getType() != 1) {
            return "client/html/index";
        }
        return "super/user/userAdd";
    }

    @ResponseBody
    @RequestMapping("/super/user/save")
    public Map<String, Object> saveUser(@RequestBody User user) {
        Map<String, Object> dataMap = new HashMap<>();
        String password = user.getPassword();
        user.setPassword(DigestUtils.md5DigestAsHex(password.getBytes()));
        if(userService.selectByUserName(user.getUsername()) == null){
            boolean isSuccess = userService.insertTeacher(user);
            dataMap.put("success", isSuccess);

        }
        return dataMap;
    }

}
