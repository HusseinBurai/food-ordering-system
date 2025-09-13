package com.example.orderingservice.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public class OrderCreateRequest {
    @NotNull
    private Integer customerId;

    @NotNull
    private List<OrderItem> items;

    @Min(0)
    private double amount;

    public Integer getCustomerId() { return customerId; }
    public void setCustomerId(Integer customerId) { this.customerId = customerId; }

    public List<OrderItem> getItems() { return items; }
    public void setItems(List<OrderItem> items) { this.items = items; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
}

class OrderItem {
    private int menuItemId;
    @Min(1)
    private int qty;

    public int getMenuItemId() { return menuItemId; }
    public void setMenuItemId(int menuItemId) { this.menuItemId = menuItemId; }

    public int getQty() { return qty; }
    public void setQty(int qty) { this.qty = qty; }
}
