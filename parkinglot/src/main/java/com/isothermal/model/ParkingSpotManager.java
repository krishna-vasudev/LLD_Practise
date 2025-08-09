package com.isothermal.model;

public interface ParkingSpotManager {
    public String generateTicket(Vehicle vehicle,ParkingSpot parkingSpot);
    public String findParkingSpotAtEntry(Vehicle vehicle);
    public String removeVehicleFromSpotAtExit(String ticketNo);
    public void addParkingSpot(ParkingSpot parkingSpot);
    public void removeParkingSpot(String parkingSpotId);
    public String calculatePayment(Ticket ticket);
}
