package com.isothermal.model;

public class ParkingSpotManagerFactory {
    private static final ParkingSpotManagerHMV parkingSpotManagerHMV=new ParkingSpotManagerHMV();
    private static final ParkingSpotManagerLMV parkingSpotManagerLMV=new ParkingSpotManagerLMV();
    private static final ParkingSpotManagerTwoWheeler parkingSpotManagerTwoWheeler=new ParkingSpotManagerTwoWheeler();


    public ParkingSpotManager getParkingSpotManager(VehicleType vehicleType){
        if(vehicleType==VehicleType.HEAVY_MOTOR_VEHICLE){
            return parkingSpotManagerHMV;
        }
        else if(vehicleType==VehicleType.LIGHT_MOTOR_VEHICLE){
            return parkingSpotManagerLMV;
        }
        else if(vehicleType==VehicleType.TWO_WHEELER){
            return parkingSpotManagerTwoWheeler;
        }
        else{
            System.out.println("Invalid Vehicle Type");
            return null;
        }
    }

}
