package com.isothermal.model;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;

public class ParkingSpotManagerAll implements ParkingSpotManager {
    private List<ParkingSpot>parkingSpots;
    private HashMap<String,Ticket>id_ticket;

    public ParkingSpotManagerAll() {
        this.parkingSpots = new ArrayList<>();
        this.id_ticket = new HashMap<String,Ticket>();
    }

    @Override
    public String generateTicket(Vehicle vehicle,ParkingSpot parkingSpot) {
        String id=UUID.randomUUID().toString();
        Ticket ticket=new Ticket(id, vehicle, parkingSpot);
        id_ticket.put(id, ticket);
        System.out.println("########This is your parking ticket#########");
        System.out.println(ticket);
        return id;
    }

    @Override
    public String findParkingSpotAtEntry(Vehicle vehicle) {
        for(ParkingSpot parkingSpot:parkingSpots){
            if(parkingSpot.isParkingSpotFree()){
                parkingSpot.parkVehicle(vehicle);
                return generateTicket(vehicle, parkingSpot);
            }
        }

        return "";
    }

    @Override
    public String removeVehicleFromSpotAtExit(String ticketNo) {
        Ticket ticket=id_ticket.getOrDefault(ticketNo,null);
        if(ticket==null){
            return "INVALID_TICKET_NO";
        }
        ticket.getParkingSpot().unparkVehicle();
        return calculatePayment(ticket);
    }

    @Override
    public void addParkingSpot(ParkingSpot parkingSpot) {
        parkingSpots.add(parkingSpot);
    }

    @Override
    public void removeParkingSpot(String parkingSpotId) {
        parkingSpots.removeIf(ps->ps.getId().equals(parkingSpotId));
    }

    @Override
    public String calculatePayment(Ticket ticket) {
        Duration duration=Duration.between(ticket.getEntryTime(),LocalDateTime.now());
        long minutes=duration.toMinutes();
        long payment=Math.max(20, minutes*2);

        return String.valueOf(payment);
    }

}
