package com.sylph.sanctuary.controller.student;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.sylph.sanctuary.model.Article;
import com.sylph.sanctuary.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class StuArticleController {

    @Autowired
    private ArticleService articleService;
    int index = 1;

    @RequestMapping("/article/list")
    public String stuArticleList(@RequestParam(value = "page", defaultValue = "1") Integer page,
                                    @RequestParam(value = "limit", defaultValue = "10") Integer limit, Model model) {
        PageHelper.startPage(page, limit);
        List<Article> articles = articleService.selectStuAll();
        PageInfo info = new PageInfo(articles);
        model.addAttribute("info", info);
        model.addAttribute("articleList", info.getList());
        //共享数据
        return "client/html/article";
    }

    @RequestMapping("/article/get")
    public String stuArticleById(@RequestParam("id") int id, Model model) {
        Article article = articleService.selectById(id);
        model.addAttribute("article", article);
        int max = articleService.selectIdMax();
        while(true){
            Article a = articleService.selectById(++index);
            if(a != null && a.getStatus() != 0){
                break;
            }
            if(index > max){
                index = 1;
                break;
            }
        }
        model.addAttribute("index", index);
        return "client/html/articleDetails";
    }

}
