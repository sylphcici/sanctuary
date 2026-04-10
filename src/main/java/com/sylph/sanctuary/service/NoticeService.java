package com.sylph.sanctuary.service;

import com.github.pagehelper.PageInfo;
import com.sylph.sanctuary.model.Notice;

import java.util.List;

public interface NoticeService {
    List<Notice> selectAllNotice();

    Notice selectById(Integer id);

    PageInfo selectByKeyWord(int page, int limit, String keyWord1, String keyWord2);

    boolean updateById(Notice notice);

    boolean deleteById(Integer id);

    boolean insert(Notice notice);

    int selectIdMax();
}
