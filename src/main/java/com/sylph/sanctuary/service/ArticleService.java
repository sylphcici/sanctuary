package com.sylph.sanctuary.service;

import com.github.pagehelper.PageInfo;
import com.sylph.sanctuary.model.Article;

import java.util.List;

public interface ArticleService {
    //查询全部文章
    List<Article> selectAll(int page,int limit);
    List<Article> selectStuAll();
    Article selectById(Integer id);
    //模糊查询
    PageInfo selectByKeyWord(int page, int limit, String keyword1, String keyword2, String keyword3);
    //添加文章
    boolean insert(Article article);
    //删除文章
    boolean deleteById(Integer id);
    //编辑文章
    boolean updateById(Article article);
    //查找id最大值
    int selectIdMax();
}
