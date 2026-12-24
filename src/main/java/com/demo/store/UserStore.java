package com.demo.store;

import com.demo.entity.UserInfo;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 内存用户仓库：注册的账号可直接登录（实验一进阶任务）。
 */
public final class UserStore {

    private static final Map<String, UserInfo> USERS = new ConcurrentHashMap<String, UserInfo>();

    static {
        UserInfo admin = new UserInfo();
        admin.setUsername("admin");
        admin.setPassword("123456");
        admin.setEmail("admin@example.com");
        USERS.put("admin", admin);
    }

    private UserStore() {
    }

    public static synchronized boolean register(UserInfo user) {
        if (user == null || user.getUsername() == null || USERS.containsKey(user.getUsername())) {
            return false;
        }
        USERS.put(user.getUsername(), user);
        return true;
    }

    public static boolean check(String username, String password) {
        UserInfo user = username == null ? null : USERS.get(username);
        return user != null && user.getPassword() != null && user.getPassword().equals(password);
    }
}
