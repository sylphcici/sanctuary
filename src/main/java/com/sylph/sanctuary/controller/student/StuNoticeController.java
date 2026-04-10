package com.sylph.sanctuary.controller.student;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.sylph.sanctuary.model.Article;
import com.sylph.sanctuary.model.Notice;
import com.sylph.sanctuary.service.NoticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class StuNoticeController {

    @Autowired
    private NoticeService noticeService;

    int index = 1;

    @RequestMapping("/noticeUi/list")
    public String clientNotice(@RequestParam(value = "page", defaultValue = "1") Integer page,
                               @RequestParam(value = "limit", defaultValue = "10") Integer limit, Model model) {
        PageHelper.startPage(page, limit);
        List<Notice> notices = noticeService.selectAllNotice();
        PageInfo infoNotice = new PageInfo(notices);
        model.addAttribute("infoNotice", infoNotice);
        model.addAttribute("noticeList", infoNotice.getList());
        //共享数据
        return "client/html/notice";
    }

    @RequestMapping("/noticeUi/get")
    public String clientNoticeByGet(@RequestParam("id") int id, Model model) {
        Notice notice = noticeService.selectById(id);
        model.addAttribute("notice", notice);
        int max = noticeService.selectIdMax();
        while(true){
            Notice a = noticeService.selectById(++index);
            if(a != null){
                break;
            }
            if(index > max){
                index = 1;
                break;
            }
        }
        model.addAttribute("index", index);
        return "client/html/noticeDetails";

    }
}
