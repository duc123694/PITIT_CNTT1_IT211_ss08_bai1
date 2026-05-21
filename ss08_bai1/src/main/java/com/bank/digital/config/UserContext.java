package com.bank.digital.config;

import org.springframework.stereotype.Component;

@Component
public class UserContext {
    private static final ThreadLocal<String> username = new ThreadLocal<>();
    private static final ThreadLocal<String> role = new ThreadLocal<>();

    public static void setUser(String username, String role) {
        UserContext.username.set(username);
        UserContext.role.set(role);
    }
    public static String getUsername() {
        return username.get();
    }
    public static String getRole() {
        return role.get();
    }
     public static void clear() {
        username.remove();
        role.remove();
    }

}
