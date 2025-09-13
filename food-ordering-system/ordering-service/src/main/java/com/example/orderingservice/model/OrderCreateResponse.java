package com.example.orderingservice.model;

public class OrderCreateResponse {
    private int orderId;
    private String status; // PAID, PAYMENT_FAILED

    public OrderCreateResponse() { }
    public OrderCreateResponse(int orderId, String status) {
        this.orderId = orderId;
        this.status = status;
    }

    public int getOrderId() { return orderId; }
    public void setOrderId(int orderId) { this.orderId = orderId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
