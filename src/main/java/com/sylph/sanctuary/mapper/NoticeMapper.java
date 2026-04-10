package com.sylph.sanctuary.mapper;

import com.sylph.sanctuary.model.Notice;

import java.util.List;

public interface NoticeMapper {
    List<Notice> selectAllNotice();

    Notice selectById(Integer id);

    List<Notice> selectByKeyWord(String keyWord1, String keyWord2);

    int updateById(Notice notice);

    int deleteById(Integer id);

    int insert(Notice notice);

    int selectIdMax();
}
