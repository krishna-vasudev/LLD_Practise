package com.isothermal.model;

import java.util.Date;
import java.util.UUID;

public class Reservation {
    private String id;
    private Vehicle vehicle;
    private Store store;
    private User user;
    private Date fromDate;
    private Date toDate;
    private ReservationStatus reservationStatus;
    private Bill bill;



    public Reservation(Vehicle vehicle, Store store, User user, Date fromDate, Date toDate,
            ReservationStatus reservationStatus) {
        this.id=UUID.randomUUID().toString();
        this.vehicle = vehicle;
        this.store = store;
        this.user = user;
        this.fromDate = fromDate;
        this.toDate = toDate;
        this.reservationStatus = reservationStatus;
        this.bill = new Bill(calculateBillAmount());
    }



    public void setReservationStatus(ReservationStatus reservationStatus) {
        this.reservationStatus = reservationStatus;
    }



    public Long calculateBillAmount(){
        Long diffInMillis=toDate.getTime()-fromDate.getTime();
        Long diffInDays=diffInMillis/(24*60*60*1000)+1;
        return  diffInDays*vehicle.getPerDaycost();
    }



    public String getId() {
        return id;
    }



    public Vehicle getVehicle() {
        return vehicle;
    }



    public Store getStore() {
        return store;
    }



    public User getUser() {
        return user;
    }



    public Date getFromDate() {
        return fromDate;
    }



    public Date getToDate() {
        return toDate;
    }



    public ReservationStatus getReservationStatus() {
        return reservationStatus;
    }



    public Bill getBill() {
        return bill;
    }



    @Override
    public String toString() {
        return "Reservation [id=" + id + ", vehicle=" + vehicle + ", store=" + store + ", user=" + user + ", fromDate="
                + fromDate + ", toDate=" + toDate + ", reservationStatus=" + reservationStatus + ", bill=" + bill + "]";
    }



}
