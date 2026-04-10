package com.sylph.sanctuary.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.sylph.sanctuary.mapper.UserMapper;
import com.sylph.sanctuary.model.User;
import com.sylph.sanctuary.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public User login(String username, String password) {
        if (username != null && password != null) {
            return userMapper.login(username, DigestUtils.md5DigestAsHex(password.getBytes()));
        }
        return null;
    }

    @Override
    public int insert(User user) {
        return userMapper.insert(user);
    }

    @Override
    public User selectByUserName(String username) {
        return userMapper.selectByUserName(username);
    }

    @Override
    public PageInfo selectByUsername(String keyword, Integer page, Integer limit) {
        PageHelper.startPage(page, limit);
        List<User> users = userMapper.getByUserName(keyword);
        PageInfo info = new PageInfo(users);
        return info;
    }

    @Override
    public int deleteById(Integer id) {
        return userMapper.deleteById(id);
    }

    @Override
    public User selectById(Integer id) {
        return userMapper.selectById(id);
    }

    @Override
    public int updateById(User user) {
        return userMapper.updateById(user);
    }

    @Override
    public boolean insertTeacher(User user) {
        try{
            int insert = userMapper.insertTeacher(user);
            if(insert > 0){
                return true;
            }else{
                throw new RuntimeException("老师添加失败！");
            }
        }catch (Exception e) {
            throw new RuntimeException("老师添加失败！" + e.getMessage());
        }
    }

    @Override
    public int updateInfoById(User user) {
        return userMapper.updateById(user);
    }

}
