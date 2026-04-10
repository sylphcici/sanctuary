package com.sylph.sanctuary.mapper;

import com.sylph.sanctuary.model.Dairy;
import com.sylph.sanctuary.model.Notice;

import java.util.List;

public interface DairyMapper {

    List<Dairy> selectByKeyWord(String keyWord1, String keyWord2, String username);

    int deleteById(Integer id);

    int updateById(Dairy dairy);

    int insert(Dairy dairy);

}
