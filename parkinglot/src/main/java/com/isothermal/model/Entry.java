package com.isothermal.model;

public class Entry {
    private ParkingSpotManagerFactory parkingSpotManagerFactory;

    public Entry(ParkingSpotManagerFactory parkingSpotManagerFactory) {
        this.parkingSpotManagerFactory = parkingSpotManagerFactory;
    }

    public void entryVehicleForParking(String vehicleNo, VehicleType vehicleType){
        ParkingSpotManager parkingSpotManager=parkingSpotManagerFactory.getParkingSpotManager(vehicleType);
        Vehicle vehicle=new Vehicle(vehicleType, vehicleNo);
        String ticketNo=parkingSpotManager.findParkingSpotAtEntry(vehicle);
        if(ticketNo.equals("")){
            System.out.println("Sorry! The parking is full");
        }
        System.out.println("This is your ticketNo:"+ticketNo);
    }
}
