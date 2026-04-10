package com.sylph.sanctuary.mapper;

import com.sylph.sanctuary.model.Article;

import java.util.List;

public interface ArticleMapper {
    //查询全部文章
    List<Article> selectAll();
    Article selectById(Integer id);
    //分页查询
    List<Article> selectByKeyWord(String keyword1,String keyword2,String keyword3);
    //添加文章
    int insert(Article article);
    int deleteById(Integer id);
    int updateById(Article record);
    int selectIdMax();
}
