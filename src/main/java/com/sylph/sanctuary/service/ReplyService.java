package com.sylph.sanctuary.service;

import com.sylph.sanctuary.model.Reply;
import org.springframework.stereotype.Service;

public interface ReplyService {
    boolean insert(Reply reply);

    boolean deleteById(Integer id);

    boolean updateById(Reply reply);
}
