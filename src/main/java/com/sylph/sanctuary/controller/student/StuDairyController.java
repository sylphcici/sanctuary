package com.sylph.sanctuary.controller.student;

import com.github.pagehelper.PageInfo;
import com.sylph.sanctuary.global.LoginSession;
import com.sylph.sanctuary.global.ServerLayResult;
import com.sylph.sanctuary.model.Dairy;
import com.sylph.sanctuary.model.Notice;
import com.sylph.sanctuary.service.DairyService;
import com.sylph.sanctuary.service.NoticeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.Map;

import static java.lang.Integer.parseInt;

@Controller
public class StuDairyController {
    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private DairyService dairyService;

    @RequestMapping("/dairyUi")
    public String dairyListUi() {
        if (LoginSession.getCurrentUser().getType() != 0) {
            return "client/html/index";
        }
        return "client/html/dairyList";
    }

    //日记列表+模糊查询
    @ResponseBody
    @RequestMapping("/student/dairy/list")
    public ServerLayResult<Notice> list(@RequestParam(value = "page", defaultValue = "1") Integer page,
                                        @RequestParam(value = "limit", defaultValue = "10") Integer limit,
                                        String keyword1, String keyword2) {
        PageInfo dairys = dairyService.selectByKeyWord(page, limit, keyword1, keyword2,LoginSession.getCurrentUser().getUsername());
        ServerLayResult result = new ServerLayResult(0, "", dairys.getTotal(), dairys.getList());
        return result;
    }

    //日记删除
    @ResponseBody
    @RequestMapping("/student/dairy/del")
    public Map<String, Object> delDairy(@RequestParam("id") int id) {
        Map<String, Object> dataMap = new HashMap<>();
        boolean isSuccess = dairyService.deleteById(id);
        dataMap.put("success", isSuccess);
        return dataMap;
    }

    @ResponseBody
    @RequestMapping("/student/dairy/deleteAll")
    public Map<String, Object> delDairyAll(@RequestBody String id) {
        Map<String, Object> dataMap = new HashMap<>();
        boolean r = false;
        String id1 = id.substring(1,id.length()-1);
        logger.info(id1);
        if(id1.equals("")){
            dataMap.put("success", r);
            return dataMap;
        }
        String[] ids = id1.split(",");  //分割id，成一个字符串数组
        int n = ids.length;
        for(int j = 0; j < n; j++){
            r = dairyService.deleteById(Integer.parseInt(ids[j]));       //循环执行删除
            if(r == false){
                break;
            }
        }
        dataMap.put("success", r);
        return dataMap;
    }

    //日记更新
    @ResponseBody
    @RequestMapping("/student/dairy/update")
    public Map<String, Object> updateDairy(@RequestBody Dairy dairy) {
        Map<String, Object> dataMap = new HashMap<>();
        boolean isSuccess = dairyService.updateById(dairy);
        dataMap.put("success", isSuccess);
        return dataMap;
    }

    //新增新闻
    @ResponseBody
    @RequestMapping("/student/dairy/save")
    public Map<String, Object> saveDairy(@RequestBody Dairy dairy) {
        Map<String, Object> dataMap = new HashMap<>();
        boolean isSuccess = dairyService.insert(dairy);
        dataMap.put("success", isSuccess);
        return dataMap;
    }

}
