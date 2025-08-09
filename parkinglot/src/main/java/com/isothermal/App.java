package com.isothermal;

import java.util.ArrayList;
import java.util.List;

import com.isothermal.model.ParkingSpot;
import com.isothermal.model.VehicleType;

/**
 * Hello world!
 */
public final class App {
    private App() {
    }

    /**
     * Says hello to the world.
     * @param args The arguments of the program.
     */
    public static void main(String[] args) {
        List<ParkingSpot>parkingSpots=new ArrayList<>();
        ParkingSpot parkingSpot1=new ParkingSpot("1", VehicleType.HEAVY_MOTOR_VEHICLE);
        parkingSpots.add(parkingSpot1);
        ParkingSpot parkingSpot2=new ParkingSpot("2", VehicleType.HEAVY_MOTOR_VEHICLE);
        parkingSpots.add(parkingSpot2);
        ParkingSpot parkingSpot3=new ParkingSpot("3", VehicleType.HEAVY_MOTOR_VEHICLE);
        parkingSpots.add(parkingSpot3);
        ParkingSpot parkingSpot4=new ParkingSpot("4", VehicleType.LIGHT_MOTOR_VEHICLE);
        parkingSpots.add(parkingSpot4);
        ParkingSpot parkingSpot5=new ParkingSpot("5", VehicleType.LIGHT_MOTOR_VEHICLE);
        parkingSpots.add(parkingSpot5);
        ParkingLotApp parkingLotApp=new ParkingLotApp();
        parkingLotApp.addParkingSpots(parkingSpots);
        parkingLotApp.startApp();
    }
}
