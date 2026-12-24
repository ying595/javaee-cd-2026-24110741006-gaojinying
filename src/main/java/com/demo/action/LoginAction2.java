package com.demo.action;

import com.demo.entity.UserInfo;
import com.demo.store.UserStore;
import com.opensymphony.xwork2.ActionContext;
import com.opensymphony.xwork2.ActionSupport;

import java.util.Map;

/**
 * 实验一任务三（方式二）：实体对象封装接收表单参数，表单 name 为 userInfo.xxx。
 */
public class LoginAction2 extends ActionSupport {

    private static final long serialVersionUID = 1L;

    private UserInfo userInfo = new UserInfo();

    @Override
    public String execute() {
        System.out.println("[LoginAction2] 注册用户：" + userInfo.getUsername());
        if (UserStore.check(userInfo.getUsername(), userInfo.getPassword())) {
            Map<String, Object> session = ActionContext.getContext().getSession();
            session.put("user", userInfo.getUsername());
            return SUCCESS;
        }
        addActionError("用户名或密码错误");
        return "error";
    }

    public UserInfo getUserInfo() {
        return userInfo;
    }

    public void setUserInfo(UserInfo userInfo) {
        this.userInfo = userInfo;
    }
}
