package com.isothermal.model;

public class Car extends Vehicle {

    public Car(Long id, String vehicleNo, String companyName, String modelNo, String kilometerDriven,
            VehicleStatus status, int noOfSeats, int average, int cc,Long perDayCost) {
        super(id, vehicleNo, companyName, modelNo, kilometerDriven, status, noOfSeats, average, cc,VehicleType.CAR,perDayCost);
        //TODO Auto-generated constructor stub
    }

}
