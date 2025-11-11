package com.bank.bank_statement_api.model;

public class User {
    private Long id;
    private String title;
    private String name;
    private String dob;
    private String mobile;

    // constructors
    public User() {}
    public User(Long id, String title, String name, String dob, String mobile) {
        this.id = id;
        this.title = title;
        this.name = name;
        this.dob = dob;
        this.mobile = mobile;
    }

    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDob() { return dob; }
    public void setDob(String dob) { this.dob = dob; }
    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }
}
