package com.sylph.sanctuary.controller.teacher;


import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.github.pagehelper.PageInfo;
import com.sylph.sanctuary.global.LoginSession;
import com.sylph.sanctuary.global.ServerLayResult;
import com.sylph.sanctuary.model.Message;
import com.sylph.sanctuary.model.Reply;
import com.sylph.sanctuary.service.MessageService;
import com.sylph.sanctuary.service.ReplyService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Controller
public class TeacherMessageController {

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    private MessageService messageService;

    @Autowired
    private ReplyService replyService;

    @RequestMapping("/messagesView")
    public String messagesUi() {
        if (LoginSession.getCurrentUser().getType() != 2) {
            return "client/html/index";
        }
        return "admin/leacots/leacotsList";
    }

    //留言列表
    @ResponseBody
    @RequestMapping("/teacher/messages/list")
    public ServerLayResult messagesList(@RequestParam(value = "page", defaultValue = "1") Integer page,
                                       @RequestParam(value = "limit", defaultValue = "10") Integer limit, String keyword1) {
        PageInfo messages = messageService.selectByKeyWord(page, limit, keyword1);
        ServerLayResult result = new ServerLayResult(0, "", messages.getTotal(), messages.getList());
        return result;
    }

    //删除
    @ResponseBody
    @RequestMapping("/teacher/message/del")
    public Map<String, Object> del(@RequestParam("id") int id) {
        Map<String, Object> dataMap = new HashMap<>();
        boolean isSuccess = false;
        Message message = messageService.selectById(id);
        Integer r_id = messageService.selectRById(id);

        //删除关联
        if (message != null) {
            boolean delReply = replyService.deleteById(r_id);
            if (delReply) {
                messageService.deleteById(id);
                isSuccess = true;
                dataMap.put("success", isSuccess);
                return dataMap;
            }
        }
        dataMap.put("success", isSuccess);
        return dataMap;
    }

    //回复
    @ResponseBody
    @RequestMapping("/teacher/message/update")
    public Map<String, Object> update(@RequestBody JSONObject json) {
        Map<String, Object> dataMap = new HashMap<>();
        boolean isSuccess = false;
        JSONObject data = JSON.parseObject(json.toJSONString());
        Integer id = data.getInteger("id");
        String messageUser = data.getString("leacotsUser");
        String content = data.getString("content");
        String replyContent = data.getString("replyContent");
        String status = data.getString("status");
        int temp = 0;
        if (status != null) {
            if (status.equals("on")) {
                temp = 1;
            }
        }
        Reply reply = new Reply(messageService.selectRById(id), replyContent, new Date(), LoginSession.getCurrentUser().getName());
        //更新回复表
        boolean updateReply = replyService.updateById(reply);
        Message message = new Message(id, content, new Date(), messageUser, reply, temp);
        //更新留言表
        boolean updateLeacot = messageService.updateById(message);
        if (updateLeacot && updateReply) {
            isSuccess = true;
            dataMap.put("success", isSuccess);
            return dataMap;
        }
        dataMap.put("success", isSuccess);
        return dataMap;
    }



}
