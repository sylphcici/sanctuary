package com.sylph.sanctuary.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.sylph.sanctuary.global.GetNowDate;
import com.sylph.sanctuary.global.LoginSession;
import com.sylph.sanctuary.mapper.NoticeMapper;
import com.sylph.sanctuary.model.Notice;
import com.sylph.sanctuary.service.NoticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class NoticeServiceImpl implements NoticeService {

    @Autowired
    private NoticeMapper noticeMapper;

    @Override
    public List<Notice> selectAllNotice() {
        return noticeMapper.selectAllNotice();
    }

    @Override
    public Notice selectById(Integer id) {
        return noticeMapper.selectById(id);
    }

    @Override
    public PageInfo selectByKeyWord(int page, int limit, String keyWord1, String keyWord2) {
        PageHelper.startPage(page, limit);
        List<Notice> notices = noticeMapper.selectByKeyWord(keyWord1,keyWord2);
        PageInfo info = new PageInfo(notices);
        return info;
    }

    @Override
    public boolean updateById(Notice notice) {
        notice.setCreateTime(new Date());
        notice.setUserOp(LoginSession.getCurrentUser().getName());
        try {
            //添加
            int insert = noticeMapper.updateById(notice);
            if (insert > 0) {
                return true;
            } else {
                throw new RuntimeException("新闻更新失败！");
            }
        } catch (Exception e) {
            throw new RuntimeException("新闻更新失败！" + e.getMessage());
        }
    }

    @Override
    public boolean deleteById(Integer id) {
        int del = noticeMapper.deleteById(id);
        if(del > 0 ){
            return true;
        }
        return false;
    }

    @Override
    public boolean insert(Notice notice) {
        notice.setCreateTime(new Date());
        notice.setUserOp(LoginSession.getCurrentUser().getName());
        try{
            int insert = noticeMapper.insert(notice);
            if(insert > 0){
                return true;
            }else{
                throw new RuntimeException("新闻添加失败！");
            }
        }catch (Exception e) {
            throw new RuntimeException("新闻添加失败！" + e.getMessage());
        }
    }

    @Override
    public int selectIdMax() {
        return noticeMapper.selectIdMax();
    }
}
