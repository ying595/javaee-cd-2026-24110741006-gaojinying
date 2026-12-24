package com.demo.action;

import com.demo.store.UserStore;
import com.opensymphony.xwork2.ActionContext;
import com.opensymphony.xwork2.ActionSupport;

import java.util.Map;

/**
 * 实验一任务三（方式一）：Action 属性直接接收表单参数。
 */
public class LoginAction1 extends ActionSupport {

    private static final long serialVersionUID = 1L;

    private String username;
    private String password;

    @Override
    public String execute() {
        System.out.println("[LoginAction1] 用户名：" + username);
        System.out.println("[LoginAction1] 密码：" + password);
        if (UserStore.check(username, password)) {
            Map<String, Object> session = ActionContext.getContext().getSession();
            session.put("user", username);
            return SUCCESS;
        }
        addActionError("用户名或密码错误");
        return "error";
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
