package com.sylph.sanctuary.controller.teacher;

import com.sylph.sanctuary.global.LoginSession;
import com.sylph.sanctuary.global.ServerLayResult;
import com.sylph.sanctuary.model.Result;
import com.sylph.sanctuary.service.ResultService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class TeacherResultController {

    @Autowired
    private ResultService resultService;

    @RequestMapping("/resultView")
    public String resultView() {
        if (LoginSession.getCurrentUser().getType() != 2) {
            return "client/html/index";
        }
        return "admin/topic/pgtestList";
    }

    //评估档案列表
    @ResponseBody
    @RequestMapping("/teacher/result/list")
    public ServerLayResult list(@RequestParam("page") int page, @RequestParam("limit") int limit, String keyword1) {
        if (keyword1 != null) {
            if (keyword1 != null && keyword1 != "") {
                List<Result> results = resultService.selectByKeyWord(page, limit, keyword1);
                ServerLayResult result = new ServerLayResult(0, "", results.size(), results);
                return result;
            }
        }
        ServerLayResult result = new ServerLayResult(0, "", resultService.count(), resultService.selectAll(page, limit));
        return result;
    }

    //删除档案
    @ResponseBody
    @RequestMapping("/teacher/result/del")
    public Map<String, Object> del(@RequestParam("id") Integer id) {
        Map<String, Object> dataMap = new HashMap<>();
        boolean delete = resultService.deleteById(id);
        dataMap.put("status", delete);
        return dataMap;
    }

}
