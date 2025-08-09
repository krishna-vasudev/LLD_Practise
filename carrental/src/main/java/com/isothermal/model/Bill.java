package com.isothermal.model;

import java.util.UUID;

public class Bill {
    private String id;
    private Long billAmount;
    private Payment payment;
    public Bill( Long billAmount) {
        this.id = UUID.randomUUID().toString();
        this.billAmount = billAmount;
    }
    public String getId() {
        return id;
    }
    public Long getBillAmount() {
        return billAmount;
    }
    public boolean isPaid() {
        return payment!=null;
    }
    public void setPayment(Payment payment) {
        this.payment = payment;
    }
    public Payment getPayment() {
        return payment;
    }

    public void payBill(PaymentMethod paymentMethod){
        this.payment=new Payment(paymentMethod, this.billAmount);
    }
    @Override
    public String toString() {
        return "Bill [id=" + id + ", billAmount=" + billAmount + ", payment=" + payment + "]";
    }




}
