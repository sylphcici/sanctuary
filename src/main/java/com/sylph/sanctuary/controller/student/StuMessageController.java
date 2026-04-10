package com.sylph.sanctuary.controller.student;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.sylph.sanctuary.global.LoginSession;
import com.sylph.sanctuary.model.Message;
import com.sylph.sanctuary.model.Reply;
import com.sylph.sanctuary.service.MessageService;
import com.sylph.sanctuary.service.ReplyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class StuMessageController {

    @Autowired
    private MessageService messageService;

    @Autowired
    private ReplyService replyService;

    @RequestMapping("/messageUi")
    public String clientArticleUi(@RequestParam(value = "page", defaultValue = "1") Integer page,
                                  @RequestParam(value = "limit", defaultValue = "10") Integer limit, Model model) {
        PageHelper.startPage(page, limit);
        String target = LoginSession.getCurrentUser().getUsername();
        List<Message> messages = messageService.selectByList(target);
        PageInfo info = new PageInfo(messages);
        model.addAttribute("messageInfo", info);
        model.addAttribute("message", info.getList());
        //共享数据
        return "client/html/leacots";
    }


    @ResponseBody
    @RequestMapping(value = "/message/add", method = RequestMethod.POST)
    public Map<String, Object> saveMessage(@RequestBody JSONObject data) {
        Map<String, Object> mapData = new HashMap<>();
        boolean isSuccess = false;
        JSONObject json = JSON.parseObject(data.toJSONString());
        //获取用户的留言内容
        String desc = json.getString("desc");
        //关联id
        int indexId = 12;
        //生成一条默认的用户评论
        Reply reply = new Reply();
        reply.setReplyContent("同学，请稍等，老师看到留言后会马上回复");
        reply.setReplyTime(new Date());
        reply.setReplyUser("老师");
        reply.setId(indexId);
        boolean insertReply = replyService.insert(reply);
        if (insertReply) {
            Message message = new Message();
            //用户留言的内容
            message.setContent(desc);
            //用户留言时间
            message.setMessageTime(new Date());
            //默认后台没有回复
            message.setStatus(0);
            //在Session中获取
            message.setMessageUser(LoginSession.getCurrentUser().getUsername());
            //生成关联
            message.setReplyId(reply);
            boolean insertMessage = messageService.insert(message);
            isSuccess = true;
            mapData.put("success", isSuccess);
            //维护一下关联ID保证每一次进来的大于上一次的ID
            indexId++;
            return mapData;
        }
        mapData.put("success", isSuccess);
        return mapData;
    }
}
