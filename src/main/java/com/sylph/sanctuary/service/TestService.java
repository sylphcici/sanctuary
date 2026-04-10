package com.sylph.sanctuary.service;

import com.sylph.sanctuary.model.Result;
import com.sylph.sanctuary.model.Test;

import java.util.List;

public interface TestService {
    //试题列表
    List<Test> selectByList();
    //指定词查询
    List<Test> selectByKeyWord(Integer page, Integer limit, String keyword1);
    //统计数量
    int count();
    //查询所有
    List<Test> selectAll(int page,int limit);
    //更新
    boolean updateById(Test test);
}
