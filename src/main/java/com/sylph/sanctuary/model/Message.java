package com.sylph.sanctuary.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

public class Message {
    private Integer id;
    private String content;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date messageTime;
    private String messageUser;
    private Reply replyId; //关联用户回复
    private Integer status;

    public Message() {
    }

    public Message(Integer id, String content, Date messageTime, String messageUser, Reply replyId, Integer status) {
        this.id = id;
        this.content = content;
        this.messageTime = messageTime;
        this.messageUser = messageUser;
        this.replyId = replyId;
        this.status = status;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Date getMessageTime() {
        return messageTime;
    }

    public void setMessageTime(Date messageTime) {
        this.messageTime = messageTime;
    }

    public String getMessageUser() {
        return messageUser;
    }

    public void setMessageUser(String messageUser) {
        this.messageUser = messageUser;
    }

    public Reply getReplyId() {
        return replyId;
    }

    public void setReplyId(Reply replyId) {
        this.replyId = replyId;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

}
