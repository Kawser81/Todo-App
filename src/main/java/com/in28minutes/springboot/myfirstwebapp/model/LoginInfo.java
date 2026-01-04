package com.in28minutes.springboot.myfirstwebapp.model;

public class LoginInfo {  // No Lombok needed here
    private String username;
    private String password;

    public LoginInfo() {}  // Default constructor

    public LoginInfo(String username, String password) {
        this.username = username;
        this.password = password;
    }

    // Public getters (Thymeleaf requires these)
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

    // Optional: toString for debug
    @Override
    public String toString() {
        return "LoginInfo{username='" + username + "', password='[HIDDEN]'}";
    }
}