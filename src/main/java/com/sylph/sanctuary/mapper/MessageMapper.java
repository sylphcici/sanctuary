package com.sylph.sanctuary.mapper;

import com.sylph.sanctuary.model.Message;
import com.sylph.sanctuary.model.Reply;

import java.util.List;

public interface MessageMapper {
    List<Message> selectAll(String username);

    int insert(Message message);

    List<Message> selectByKeyWord(String keyword1);

    int deleteById(Integer id);

    Message selectById(Integer id);

    int selectRById(Integer id);

    int updateById(Message message);
}
