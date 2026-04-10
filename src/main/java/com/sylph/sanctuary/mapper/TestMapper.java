package com.sylph.sanctuary.mapper;

import com.sylph.sanctuary.model.Result;
import com.sylph.sanctuary.model.Test;

import java.util.List;

public interface TestMapper {
    List<Test> selectAll();
    int count();
    List<Test> selectByKeyWord(String keyword1);
    int updateById(Test test);
}
