package com.sylph.sanctuary.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

public class Test {
    private Integer id;
    private String  testContent;
    private String referAnswer;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone="GMT+8")
    private Date testTime;

    private String userOp;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTestContent() {
        return testContent;
    }

    public void setTestContent(String testContent) {
        this.testContent = testContent;
    }

    public String getReferAnswer() {
        return referAnswer;
    }

    public void setReferAnswer(String referAnswer) {
        this.referAnswer = referAnswer;
    }

    public Date getTestTime() {
        return testTime;
    }

    public void setTestTime(Date testTime) {
        this.testTime = testTime;
    }

    public String getUserOp() {
        return userOp;
    }

    public void setUserOp(String userOp) {
        this.userOp = userOp;
    }

    @Override
    public String toString() {
        return "Test{" +
                "id=" + id +
                ", testContent='" + testContent + '\'' +
                ", referAnswer='" + referAnswer + '\'' +
                ", testTime=" + testTime +
                ", userOp='" + userOp + '\'' +
                '}';
    }
}
