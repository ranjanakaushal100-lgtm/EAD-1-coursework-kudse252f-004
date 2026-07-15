package com.travel.model;

public class User {
    private int id;
    private String name;
    private String mobile;
    private String username;
    private String password;
    private String role;

    
    public User(int id, String name, String mobile, String username, String password, String role) {
        this.id = id;
        this.name = name;
        this.mobile = mobile;
        this.username = username;
        this.password = password;
        this.role = role;
    }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getMobile() { return mobile; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getRole() { return role; }
}