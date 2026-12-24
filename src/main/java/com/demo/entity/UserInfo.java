package com.demo.entity;

import java.io.Serializable;

/**
 * 用户实体：实验一注册/登录案例使用，实验三登录会话沿用。
 */
public class UserInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    private String username;
    private String password;
    private String email;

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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
