package com.DTO;

import java.time.LocalDateTime;

public class InvoiceDTO {
    public String id;
    public String userEmail;
    public double amount;
    public LocalDateTime purchaseDateTime = LocalDateTime.now();
    public String paymentType;
    public String invoiceNumber;
    public String invoiceDownloadURL;
    public String Status;
    public String subscriptionPlan;
    public String serviceType;

    public InvoiceDTO() {}
    public InvoiceDTO(String id, String userEmail, double amount, LocalDateTime purchaseDateTime, String paymentType, String invoiceNumber, String invoiceDownloadURL, String status, String subscriptionPlan, String serviceType) {
        this.id = id;
        this.userEmail = userEmail;
        this.amount = amount;
        this.purchaseDateTime = purchaseDateTime;
        this.paymentType = paymentType;
        this.invoiceNumber = invoiceNumber;
        this.invoiceDownloadURL = invoiceDownloadURL;
        this.Status = status;
        this.subscriptionPlan = subscriptionPlan;
        this.serviceType = serviceType;
    }



    // Getters and Setters
}
