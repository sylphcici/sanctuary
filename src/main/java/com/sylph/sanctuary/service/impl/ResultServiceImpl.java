package com.sylph.sanctuary.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.sylph.sanctuary.mapper.ResultMapper;
import com.sylph.sanctuary.model.Result;
import com.sylph.sanctuary.service.ResultService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResultServiceImpl implements ResultService {

    @Autowired
    private ResultMapper resultMapper;

    @Override
    public boolean insert(Result testResult) {
        return resultMapper.insert(testResult);
    }

    @Override
    public List<Result> selectByKeyWord(int page, int limit, String keyWord1) {
        //分页
        PageHelper.startPage(page, limit);
        List<Result> results = resultMapper.selectByKeyWord(keyWord1);
        PageInfo info = new PageInfo(results);
        return info.getList();
    }

    @Override
    public int count() {
        return resultMapper.count();
    }

    @Override
    public List<Result> selectAll(int page, int limit) {
        return resultMapper.selectAll();
    }

    @Override
    public boolean deleteById(Integer id) {
        int del = resultMapper.deleteById(id);
        if(del > 0){
            return true;
        }
        return false;
    }
}
