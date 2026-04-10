package com.sylph.sanctuary.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.sylph.sanctuary.global.LoginSession;
import com.sylph.sanctuary.mapper.TestMapper;
import com.sylph.sanctuary.model.Result;
import com.sylph.sanctuary.model.Test;
import com.sylph.sanctuary.service.TestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class TestServiceImpl implements TestService {
    @Autowired
    private TestMapper testMapper;

    @Override
    public List<Test> selectByList() {
        return testMapper.selectAll();
    }

    @Override
    public List<Test> selectByKeyWord(Integer page, Integer limit, String keyword1) {
        PageHelper.startPage(page, limit);
        List<Test> tests = testMapper.selectByKeyWord(keyword1);
        PageInfo info = new PageInfo(tests);
        return info.getList();
    }

    @Override
    public int count() {
        return testMapper.count();
    }

    @Override
    public List<Test> selectAll(int page, int limit) {
        //分页
        PageHelper.startPage(page, limit);
        List<Test> tests = testMapper.selectAll();
        PageInfo info = new PageInfo(tests);
        return info.getList();
    }

    @Override
    public boolean updateById(Test test) {
        try {
            test.setTestTime(new Date());
            //从登录Session获得，操作用户
            test.setUserOp(LoginSession.getCurrentUser().getName());
            int update = testMapper.updateById(test);
            if (update > 0) {
                return true;
            } else {
                throw new RuntimeException("数据库异常....");
            }
        } catch (Exception e) {
            throw new RuntimeException("服务器异常...."+e.getMessage());
        }
    }


}
