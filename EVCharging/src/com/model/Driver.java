package com.model;

public class Driver {
    private User user;            // the driver's id, name, email and phone live inside User
    private String licenseNo;
    private double walletBalance;

    public Driver() {
    }

    public Driver(User user, String licenseNo, double walletBalance) {
        this.user = user;
        this.licenseNo = licenseNo;
        this.walletBalance = walletBalance;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getLicenseNo() {
        return licenseNo;
    }

    public void setLicenseNo(String licenseNo) {
        this.licenseNo = licenseNo;
    }

    public double getWalletBalance() {
        return walletBalance;
    }

    public void setWalletBalance(double walletBalance) {
        this.walletBalance = walletBalance;
    }

    @Override
    public String toString() {
        return "Driver{" +
                "user=" + user +
                ", licenseNo='" + licenseNo + '\'' +
                ", walletBalance=" + walletBalance +
                '}';
    }
}
