package com.demo.action;

import com.opensymphony.xwork2.ActionContext;
import com.opensymphony.xwork2.ActionSupport;

import java.util.Map;

/**
 * 实验三：注销，销毁会话。
 */
public class LogoutAction extends ActionSupport {

    private static final long serialVersionUID = 1L;

    @Override
    public String execute() {
        Map<String, Object> session = ActionContext.getContext().getSession();
        session.clear();
        session.remove("user");
        return SUCCESS;
    }
}
