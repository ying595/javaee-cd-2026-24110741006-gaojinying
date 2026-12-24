package com.demo.action;

import com.demo.entity.UserInfo;
import com.demo.store.UserStore;
import com.opensymphony.xwork2.ActionSupport;

/**
 * 实验一任务五：注册案例，注册成功后账号可直接登录（保存到内存集合）。
 */
public class RegisterAction extends ActionSupport {

    private static final long serialVersionUID = 1L;

    private UserInfo userInfo = new UserInfo();

    @Override
    public String execute() {
        System.out.println("[RegisterAction] 注册用户：" + userInfo.getUsername()
                + "，邮箱：" + userInfo.getEmail());
        if (userInfo.getUsername() == null || userInfo.getUsername().trim().isEmpty()) {
            addActionError("用户名不能为空");
            return "error";
        }
        if (UserStore.register(userInfo)) {
            addActionMessage("注册成功，请使用新账号登录");
            return SUCCESS;
        }
        addActionError("用户名已存在，请换一个试试");
        return "error";
    }

    public UserInfo getUserInfo() {
        return userInfo;
    }

    public void setUserInfo(UserInfo userInfo) {
        this.userInfo = userInfo;
    }
}
