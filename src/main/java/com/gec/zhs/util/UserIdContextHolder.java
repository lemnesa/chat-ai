package com.gec.zhs.util;

import com.gec.zhs.entity.pojo.User;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-04-13
 * @description
 */
public class UserIdContextHolder {
    private static final ThreadLocal<Integer> userIdThreadLocal = new ThreadLocal<>();

    public static void setUserId(Integer userId) {
        userIdThreadLocal.set(userId);
    }

    public static Integer getUserId() {
        return userIdThreadLocal.get();
    }

    public static void removeUserId() {
        userIdThreadLocal.remove();
    }

}
