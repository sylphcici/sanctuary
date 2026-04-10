package com.sylph.sanctuary.mapper;

import com.sylph.sanctuary.model.Reply;

public interface ReplyMapper {
    int insert(Reply reply);

    int deleteById(Integer id);

    int updateById(Reply reply);
}
