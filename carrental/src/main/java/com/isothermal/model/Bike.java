package com.isothermal.model;

public class Bike extends Vehicle {

    public Bike(Long id, String vehicleNo, String companyName, String modelNo, String kilometerDriven,
            VehicleStatus status, int noOfSeats, int average, int cc,Long perDayCost) {
        super(id, vehicleNo, companyName, modelNo, kilometerDriven, status, noOfSeats, average, cc, VehicleType.BIKE,perDayCost);
        //TODO Auto-generated constructor stub
    }

}
