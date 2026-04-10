package com.sylph.sanctuary.service;

import com.github.pagehelper.PageInfo;
import com.sylph.sanctuary.model.Message;
import com.sylph.sanctuary.model.Reply;

import java.util.List;

public interface MessageService {
    List<Message> selectByList(String username);

    boolean insert(Message message);

    PageInfo selectByKeyWord(Integer page, Integer limit, String keyword1);

    Message selectById(Integer id);

    boolean deleteById(Integer id);

    Integer selectRById(Integer id);

    boolean updateById(Message message);
}
