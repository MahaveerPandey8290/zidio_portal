package com.entity;

public class UserPaymentStatus {
    
    private String userId;
    private String paymentStatus;
    private String lastPaymentDate;

    public UserPaymentStatus(String userId, String paymentStatus, String lastPaymentDate) {
        this.userId = userId;
        this.paymentStatus = paymentStatus;
        this.lastPaymentDate = lastPaymentDate;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public String getLastPaymentDate() {
        return lastPaymentDate;
    }

    public void setLastPaymentDate(String lastPaymentDate) {
        this.lastPaymentDate = lastPaymentDate;
    }
    
}
