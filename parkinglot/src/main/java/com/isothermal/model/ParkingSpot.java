package com.isothermal.model;

public class ParkingSpot {
    private String id;
    private Vehicle vehicle;
    private VehicleType vehicleType;

    public ParkingSpot(String id, VehicleType vehicleType) {
        this.id = id;
        this.vehicle = null;
        this.vehicleType = vehicleType;
    }
    public String getId() {
        return id;
    }
    public Vehicle getVehicle() {
        return vehicle;
    }
    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public void parkVehicle(Vehicle vehicle){
        if(!this.isParkingSpotFree()){
            System.out.println("This parking spot is already occupied");
            return;
        }
        if(vehicle.getVehicleType()!=this.vehicleType){
            System.out.println("Parking Spot Type not apt for this vehicle");
            return;
        }
        this.vehicle=vehicle;
    }

    public void unparkVehicle(){
        if(this.isParkingSpotFree()){
            System.out.println("The parking spot is already empty!");
            return;
        }
        this.vehicle=null;
    }

    public boolean isParkingSpotFree(){
        if(this.vehicle==null){
            return true;
        }
        return false;
    }





}
