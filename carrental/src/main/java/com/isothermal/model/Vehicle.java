package com.isothermal.model;

public class Vehicle {
    private Long id;
    private String vehicleNo;
    private String companyName;
    private String modelNo;
    private String kilometerDriven;
    private VehicleStatus status;
    private int noOfSeats;
    private int average;
    private int cc;
    private VehicleType vehicleType;
    private Long perDaycost;



    public Vehicle(Long id, String vehicleNo, String companyName, String modelNo, String kilometerDriven,
            VehicleStatus status, int noOfSeats, int average, int cc, VehicleType vehicleType, Long perDaycost) {
        this.id = id;
        this.vehicleNo = vehicleNo;
        this.companyName = companyName;
        this.modelNo = modelNo;
        this.kilometerDriven = kilometerDriven;
        this.status = status;
        this.noOfSeats = noOfSeats;
        this.average = average;
        this.cc = cc;
        this.vehicleType = vehicleType;
        this.perDaycost = perDaycost;
    }


    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getVehicleNo() {
        return vehicleNo;
    }
    public void setVehicleNo(String vehicleNo) {
        this.vehicleNo = vehicleNo;
    }
    public String getCompanyName() {
        return companyName;
    }
    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }
    public String getModelNo() {
        return modelNo;
    }
    public void setModelNo(String modelNo) {
        this.modelNo = modelNo;
    }
    public String getKilometerDriven() {
        return kilometerDriven;
    }
    public void setKilometerDriven(String kilometerDriven) {
        this.kilometerDriven = kilometerDriven;
    }
    public VehicleStatus getStatus() {
        return status;
    }
    public void setStatus(VehicleStatus status) {
        this.status = status;
    }
    public int getNoOfSeats() {
        return noOfSeats;
    }
    public void setNoOfSeats(int noOfSeats) {
        this.noOfSeats = noOfSeats;
    }
    public int getAverage() {
        return average;
    }
    public void setAverage(int average) {
        this.average = average;
    }
    public int getCc() {
        return cc;
    }
    public void setCc(int cc) {
        this.cc = cc;
    }


    public VehicleType getVehicleType() {
        return vehicleType;
    }


    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }


    public Long getPerDaycost() {
        return perDaycost;
    }


    public void setPerDaycost(Long perDaycost) {
        this.perDaycost = perDaycost;
    }


}
