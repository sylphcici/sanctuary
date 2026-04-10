package com.sylph.sanctuary.service;

import com.github.pagehelper.PageInfo;
import com.sylph.sanctuary.model.Dairy;
import com.sylph.sanctuary.model.Notice;

public interface DairyService {
    PageInfo selectByKeyWord(int page, int limit, String keyWord1, String keyWord2, String username);

    boolean deleteById(Integer id);

    boolean updateById(Dairy dairy);

    boolean insert(Dairy dairy);
}
