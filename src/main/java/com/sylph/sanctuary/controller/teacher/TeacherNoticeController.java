package com.sylph.sanctuary.controller.teacher;

import com.github.pagehelper.PageInfo;
import com.sylph.sanctuary.global.LoginSession;
import com.sylph.sanctuary.global.ServerLayResult;
import com.sylph.sanctuary.model.Notice;
import com.sylph.sanctuary.service.NoticeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.HashMap;
import java.util.Map;

@Controller
public class TeacherNoticeController {

    @Autowired
    private NoticeService noticeService;

    @RequestMapping("/noticeUi")
    public String noticeListUi() {
        if (LoginSession.getCurrentUser().getType() != 2) {
            return "client/html/index";
        }
        return "admin/notice/noticeList";
    }

    //新闻列表+模糊查询
    @ResponseBody
    @RequestMapping("/teacher/notice/list")
    public ServerLayResult<Notice> list(@RequestParam(value = "page", defaultValue = "1") Integer page,
                                        @RequestParam(value = "limit", defaultValue = "10") Integer limit,
                                        String keyword1, String keyword2) {
        PageInfo notices = noticeService.selectByKeyWord(page, limit, keyword1, keyword2);
        ServerLayResult result = new ServerLayResult(0, "", notices.getTotal(), notices.getList());
        return result;
    }

    //新闻更新
    @ResponseBody
    @RequestMapping("/teacher/notice/update")
    public Map<String, Object> updateNotice(@RequestBody Notice notice) {
        Map<String, Object> dataMap = new HashMap<>();
        boolean isSuccess = noticeService.updateById(notice);
        dataMap.put("success", isSuccess);
        return dataMap;
    }

    //新闻删除
    @ResponseBody
    @RequestMapping("/teacher/notice/del")
    public Map<String, Object> delNotice(@RequestParam("id") int id) {
        Map<String, Object> dataMap = new HashMap<>();
        boolean isSuccess = noticeService.deleteById(id);
        dataMap.put("success", isSuccess);
        return dataMap;
    }

    //新增新闻
    @RequestMapping("/noticeUiAdd")
    public String noticeAddUi() {
        if (LoginSession.getCurrentUser().getType() != 2) {
            return "client/html/index";
        }
        return "admin/notice/noticeAdd";
    }

    @ResponseBody
    @RequestMapping("/teacher/notice/save")
    public Map<String, Object> saveNotice(@RequestBody Notice notice) {
        Map<String, Object> dataMap = new HashMap<>();
        boolean isSuccess = noticeService.insert(notice);
        dataMap.put("success", isSuccess);
        return dataMap;
    }
}
