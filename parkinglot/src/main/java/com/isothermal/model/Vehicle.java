package com.isothermal.model;

public class Vehicle {
    private VehicleType vehicleType;
    private String vehicleNo;
    public Vehicle(VehicleType vehicleType, String vehicleNo) {
        this.vehicleType = vehicleType;
        this.vehicleNo = vehicleNo;
    }
    public VehicleType getVehicleType() {
        return vehicleType;
    }
    public String getVehicleNo() {
        return vehicleNo;
    }
    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }
    public void setVehicleNo(String vehicleNo) {
        this.vehicleNo = vehicleNo;
    }


}
