package com.sylph.sanctuary.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.sylph.sanctuary.global.LoginSession;
import com.sylph.sanctuary.mapper.DairyMapper;
import com.sylph.sanctuary.mapper.NoticeMapper;
import com.sylph.sanctuary.model.Dairy;
import com.sylph.sanctuary.model.Notice;
import com.sylph.sanctuary.service.DairyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class DairyServiceImpl implements DairyService {
    @Autowired
    private DairyMapper dairyMapper;

    @Override
    public PageInfo selectByKeyWord(int page, int limit, String keyWord1, String keyWord2, String username) {
        PageHelper.startPage(page, limit);
        List<Dairy> dairys = dairyMapper.selectByKeyWord(keyWord1,keyWord2,username);
        PageInfo info = new PageInfo(dairys);
        return info;
    }

    @Override
    public boolean deleteById(Integer id) {
        int del = dairyMapper.deleteById(id);
        if(del > 0 ){
            return true;
        }
        return false;
    }

    @Override
    public boolean updateById(Dairy dairy) {
        dairy.setCreateTime(new Date());
        dairy.setUserOp(LoginSession.getCurrentUser().getUsername());
        try {
            //添加
            int insert = dairyMapper.updateById(dairy);
            if (insert > 0) {
                return true;
            } else {
                throw new RuntimeException("日记更新失败！");
            }
        } catch (Exception e) {
            throw new RuntimeException("日记更新失败！" + e.getMessage());
        }
    }

    @Override
    public boolean insert(Dairy dairy) {
        dairy.setCreateTime(new Date());
        dairy.setUserOp(LoginSession.getCurrentUser().getUsername());
        try{
            int insert = dairyMapper.insert(dairy);
            if(insert > 0){
                return true;
            }else{
                throw new RuntimeException("日记添加失败！");
            }
        }catch (Exception e) {
            throw new RuntimeException("日记添加失败！" + e.getMessage());
        }
    }
}
