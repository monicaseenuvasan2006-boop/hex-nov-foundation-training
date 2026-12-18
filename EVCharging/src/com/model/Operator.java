package com.model;

public class Operator {
    private User user;            // operator's id, name, email and phone live inside User
    private String companyName;

    public Operator() {
    }

    public Operator(User user, String companyName) {
        this.user = user;
        this.companyName = companyName;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    @Override
    public String toString() {
        return "Operator{" +
                "user=" + user +
                ", companyName='" + companyName + '\'' +
                '}';
    }
}
