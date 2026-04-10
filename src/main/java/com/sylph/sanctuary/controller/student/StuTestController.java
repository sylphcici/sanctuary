package com.sylph.sanctuary.controller.student;

import com.sylph.sanctuary.global.LoginSession;
import com.sylph.sanctuary.model.Result;
import com.sylph.sanctuary.service.ResultService;
import com.sylph.sanctuary.service.TestService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Controller
public class StuTestController {

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private TestService testService;

    @Autowired
    private ResultService resultService;

    @RequestMapping("/testsUi")
    public String stuTestsUi(Model model) {

        model.addAttribute("testList", testService.selectByList());
        //共享数据
        return "client/html/pgtest";
    }

     @ResponseBody
     @RequestMapping("/tests/add")
     public Map<String, Object> addTests(@RequestParam("count") Integer count, @RequestParam("result") String result) {
         Map<String, Object> mapData = new HashMap<>();
         Result testResult = new Result();
         testResult.setTestResult(result);
         testResult.setResultTime(new Date());
         //session中获取数据
         testResult.setUserOp(LoginSession.getCurrentUser().getUsername());
         testResult.setTestScore(count);
         logger.info("------------------------------------");
         //插入数据库
         boolean insert = resultService.insert(testResult);
         mapData.put("status", insert);
         return mapData;
     }

}
