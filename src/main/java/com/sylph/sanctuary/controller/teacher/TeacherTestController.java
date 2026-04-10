package com.sylph.sanctuary.controller.teacher;

import com.sylph.sanctuary.global.LoginSession;
import com.sylph.sanctuary.global.ServerLayResult;
import com.sylph.sanctuary.model.Test;
import com.sylph.sanctuary.service.TestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class TeacherTestController {
    @Autowired
    private TestService testService;

    @RequestMapping("/testView")
    public String topicView() {
        if (LoginSession.getCurrentUser().getType()!=2) {
            return "client/html/index";
        }
        return "admin/topic/topicList";
    }

    //题目列表
    @ResponseBody
    @RequestMapping("/teacher/test/list")
    public ServerLayResult list(@RequestParam("page") Integer page,
                                @RequestParam("limit") Integer limit, String keyword1) {
        if (keyword1 != null) {
            List<Test> topics = testService.selectByKeyWord(page, limit, keyword1);
            ServerLayResult result = new ServerLayResult(0, "", topics.size(), topics);
            return result;
        }
        //封装数据
        ServerLayResult result = new ServerLayResult(0, "", testService.count(), testService.selectAll(page, limit));
        return result;
    }

    //题目修改
    @ResponseBody
    @RequestMapping(value = "/teacher/test/update", method = RequestMethod.POST)
    public Map<String, Object> update(@RequestBody Test test) {
        Map<String, Object> dataMap = new HashMap<>();
        boolean update = testService.updateById(test);
        dataMap.put("status", update);
        return dataMap;
    }


}
