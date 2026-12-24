package com.demo.action;

import com.opensymphony.xwork2.ActionSupport;

/**
 * 实验一任务二：第一个 Struts2 程序。
 */
public class HelloAction extends ActionSupport {

    private static final long serialVersionUID = 1L;

    private String message;

    @Override
    public String execute() {
        message = "Hello, Struts 2！欢迎来到短视频器材租赁与排期系统！当前服务器时间："
                + new java.util.Date();
        return SUCCESS;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
