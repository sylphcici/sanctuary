package com.sylph.sanctuary.service.impl;

import com.sylph.sanctuary.mapper.ReplyMapper;
import com.sylph.sanctuary.model.Reply;
import com.sylph.sanctuary.service.ReplyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ReplyServiceImpl implements ReplyService {

    @Autowired
    ReplyMapper replyMapper;

    @Override
    public boolean insert(Reply reply) {
        try {
            int insert = replyMapper.insert(reply);
            if (insert > 0) {
                return true;
            } else {
                throw new RuntimeException("数据库异常....");
            }
        } catch (Exception e) {
            throw new RuntimeException("后台异常...."+e.getMessage());
        }
    }

    @Override
    public boolean deleteById(Integer id) {
        int del = replyMapper.deleteById(id);
        if (del > 0) {
            return true;
        }
        return false;
    }

    @Override
    public boolean updateById(Reply reply) {
        try {
            int update = replyMapper.updateById(reply);
            if (update > 0) {
                return true;
            } else {
                throw new RuntimeException("数据库异常...");
            }
        } catch (Exception e) {
            throw new RuntimeException("服务器异常...." + e.getMessage());
        }
    }
}
