package com.isothermal.model;

public class Exit {
    private ParkingSpotManagerFactory parkingSpotManagerFactory;

    public Exit(ParkingSpotManagerFactory parkingSpotManagerFactory) {
        this.parkingSpotManagerFactory = parkingSpotManagerFactory;
    }

    public String exitVehicleFromParking(String ticketNo,VehicleType vehicleType){
        ParkingSpotManager parkingSpotManager=parkingSpotManagerFactory.getParkingSpotManager(vehicleType);
        String payment=parkingSpotManager.removeVehicleFromSpotAtExit(ticketNo);

        System.out.println("Please make a payment of Rs."+payment);
        return payment;
    }

    public void makePayment(String payment,PaymentType paymentType){
        //TO-DO: PaymenType Implementation;
        System.out.println("Payment of Rs."+payment+" made through "+paymentType);
    }
}
