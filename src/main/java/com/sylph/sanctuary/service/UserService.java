package com.sylph.sanctuary.service;

import com.github.pagehelper.PageInfo;
import com.sylph.sanctuary.model.User;

public interface UserService {
    //登录
    User login(String username, String password);
    //注册
    int insert(User user);
    //查找重复昵称
    User selectByUserName(String username);
    //用户列表
    PageInfo selectByUsername(String keyword, Integer page, Integer limit);
    //删除用户
    int deleteById(Integer id);
    //封装密码
    User selectById(Integer id);
    //更新信息
    int updateById(User user);
    //新增老师
    boolean insertTeacher(User user);
    //个人维护
    int updateInfoById(User user);
}
