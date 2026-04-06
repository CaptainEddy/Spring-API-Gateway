package com.cob.entity;

public class OrderEntity {

    private String orderId;
    private String orderStatus;
    private int quantity;

    public OrderEntity(String orderId, String orderStatus, int quantity) {
        this.orderId = orderId;
        this.orderStatus = orderStatus;
        this.quantity = quantity;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "OrderEntity{" +
                "orderId='" + orderId + '\'' +
                ", orderStatus='" + orderStatus + '\'' +
                ", quantity=" + quantity +
                '}';
    }
}
