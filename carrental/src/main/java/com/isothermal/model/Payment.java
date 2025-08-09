package com.isothermal.model;

import java.util.UUID;

public class Payment {
    private String id;
    private PaymentMethod paymentMethod;
    private Long paymentAmount;
    public Payment( PaymentMethod paymentMethod, Long paymentAmount) {
        this.id = UUID.randomUUID().toString();
        this.paymentMethod = paymentMethod;
        this.paymentAmount = paymentAmount;
        System.out.println("Payment of Rs."+paymentAmount+" made through "+paymentMethod);
    }
    public String getId() {
        return id;
    }
    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }
    public Long getPaymentAmount() {
        return paymentAmount;
    }
    @Override
    public String toString() {
        return "Payment [id=" + id + ", paymentMethod=" + paymentMethod + ", paymentAmount=" + paymentAmount + "]";
    }




}
