package com.sylph.sanctuary.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.sylph.sanctuary.mapper.ArticleMapper;
import com.sylph.sanctuary.model.Article;
import com.sylph.sanctuary.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class ArticleServiceImpl implements ArticleService {

    @Autowired
    private ArticleMapper articleMapper;

    @Override
    public List<Article> selectAll(int page,int limit) {
        //实现分页
        PageHelper.startPage(page, limit);
        List<Article> articles = articleMapper.selectAll();
        PageInfo info = new PageInfo(articles);
        return info.getList();
    }

    @Override
    public List<Article> selectStuAll() {
        return articleMapper.selectAll();
    }

    @Override
    public Article selectById(Integer id) {
        return articleMapper.selectById(id);
    }

    @Override
    public PageInfo selectByKeyWord(int page, int limit, String keyword1, String keyword2, String keyword3) {
        //实现分页
        PageHelper.startPage(page, limit);
        List<Article> articles = articleMapper.selectByKeyWord(keyword1, keyword2, keyword3);
        PageInfo info = new PageInfo(articles);
        return info;
    }

    @Override
    public boolean insert(Article article) {
        if (article.getAuthor() != null && !"".equals(article.getAuthor())) {
            //创建时间和更新时间
            article.setCreateTime(new Date());
            try {
                int insert = articleMapper.insert(article);
                if (insert > 0) {
                    return true;
                } else {
                    throw new RuntimeException("添加文章失败");
                }
            } catch (Exception e) {
                throw new RuntimeException("添加文章失败" + e.getMessage());
            }
        } else {
            throw new RuntimeException("文章作者不能为空！");
        }
    }

    @Override
    public boolean deleteById(Integer id) {
        int del = articleMapper.deleteById(id);
        if (del > 0) {
            return true;
        }
        return false;
    }

    @Override
    public boolean updateById(Article article) {
        if (article.getAuthor() != null && !"".equals(article.getAuthor())) {
            //创建时间和更新时间
            article.setCreateTime(new Date());
            try {
                int update = articleMapper.updateById(article);
                if (update > 0) {
                    return true;
                } else {
                    throw new RuntimeException("添加文章失败");
                }
            } catch (Exception e) {
                throw new RuntimeException("添加文章失败" + e.getMessage());
            }
        } else {
            throw new RuntimeException("文章作者不能为空！");
        }
    }

    @Override
    public int selectIdMax() {
        return articleMapper.selectIdMax();
    }
}
