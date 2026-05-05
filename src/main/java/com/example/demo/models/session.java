package com.example.demo.models;

public class session {

    private static String role;
    private static String username;

    // SET SESSION
    public static void setSession(String user, String r) {
        username = user;
        role = r;
    }

    // GETTERS
    public static String getRole() {
        return role;
    }

    public static String getUsername() {
        return username;
    }

    // CHECK LOGIN
    public static boolean isLoggedIn() {
        return username != null && role != null;
    }

    // CLEAR SESSION (LOGOUT)
    public static void clear() {
        username = null;
        role = null;
    }
}