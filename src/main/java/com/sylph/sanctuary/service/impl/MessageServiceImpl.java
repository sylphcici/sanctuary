package com.sylph.sanctuary.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.sylph.sanctuary.mapper.MessageMapper;
import com.sylph.sanctuary.model.Message;
import com.sylph.sanctuary.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MessageServiceImpl implements MessageService {

    @Autowired
    private MessageMapper messageMapper;

    @Override
    public List<Message> selectByList(String username) {
        return messageMapper.selectAll(username);
    }

    @Override
    public boolean insert(Message message) {
        try {
            int insert = messageMapper.insert(message);
            if (insert > 0) {
                return true;
            } else {
                throw new RuntimeException("服务器忙，稍后工作！");
            }
        } catch (Exception e) {
            throw new RuntimeException("服务器卡顿，留言添加失败！"+e.getMessage());
        }
    }

    @Override
    public PageInfo selectByKeyWord(Integer page, Integer limit, String keyword1) {
        //实现分页
        PageHelper.startPage(page, limit);
        List<Message> messages = messageMapper.selectByKeyWord(keyword1);
        PageInfo info = new PageInfo(messages);
        return info;
    }

    @Override
    public Message selectById(Integer id) {
        return messageMapper.selectById(id);
    }

    @Override
    public boolean deleteById(Integer id) {
        int del = messageMapper.deleteById(id);
        if (del > 0) {
            return true;
        }
        return false;
    }

    @Override
    public Integer selectRById(Integer id) {
        return messageMapper.selectRById(id);
    }

    @Override
    public boolean updateById(Message message) {
        try {
            int update = messageMapper.updateById(message);
            if (update > 0) {
                return true;
            } else {
                throw new RuntimeException("服务器卡顿，稍后就回来！");
            }
        } catch (Exception e) {
            throw new RuntimeException("服务器卡顿，留言修改失败！"+e.getMessage());
        }
    }
}
