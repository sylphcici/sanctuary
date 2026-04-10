package com.sylph.sanctuary.mapper;

import com.sylph.sanctuary.model.Result;

import java.util.List;

public interface ResultMapper {
    boolean insert(Result testResult);

    List<Result> selectByKeyWord(String keyWord1);

    int count();

    List<Result> selectAll();

    int deleteById(Integer id);
}
