package com.example.paymentservice.model;

public class PaymentResponse {
    private int paymentId;
    private String status; // SUCCESS, DECLINED

    public PaymentResponse() { }
    public PaymentResponse(int paymentId, String status) {
        this.paymentId = paymentId;
        this.status = status;
    }

    public int getPaymentId() { return paymentId; }
    public void setPaymentId(int paymentId) { this.paymentId = paymentId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
