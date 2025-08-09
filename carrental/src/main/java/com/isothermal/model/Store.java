package com.isothermal.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Store {
    private List<Vehicle>vehicles;
    private List<Reservation>reservations;
    private List<Reservation>completedORCancelledReservations;
    private int id;
    private Location location;

    public Store(List<Vehicle> vehicles, List<Reservation> reservations, int id, Location location) {
        this.vehicles = vehicles;
        this.reservations = reservations;
        this.id = id;
        this.location = location;
        this.completedORCancelledReservations=new ArrayList<>();
    }

    public void addVehicles(List<Vehicle>vehicles){
        for(Vehicle vehicle: vehicles){
            if(this.vehicles.stream().anyMatch(v->v.getId()==vehicle.getId())){
                continue;
            }
            this.vehicles.add(vehicle);
        }
    }

    public Reservation createReservation(Vehicle vehicle,User user,Date fromDate,Date toDate,ReservationStatus reservationStatus){
        Reservation reservation=new Reservation(vehicle, this, user, fromDate, toDate, reservationStatus);
        reservations.add(reservation);
        System.out.println("Reservation done!\n"+reservation);
        return reservation;
    }

    public void completeReservation(String reservationId){
        List<Reservation>removed=reservations.stream().filter(r->r.getId()==reservationId).toList();
        for(Reservation r:removed){
            r.setReservationStatus(ReservationStatus.COMPLETED);
        }
        reservations.removeIf(r->r.getId()==reservationId);
        completedORCancelledReservations.addAll(removed);
    }

    public List<Vehicle> filterAvailableVehicles(Date fromDate,Date toDate){
        List<Vehicle>availableVehicles=new ArrayList<>();
        for(Vehicle v:vehicles){
            boolean isAvailable=true;
            for(Reservation r:reservations){
                if(r.getVehicle().getId()==v.getId()){
                    if(!(toDate.before(r.getFromDate()) || fromDate.after(r.getToDate()))){
                        isAvailable=false;
                    }
                }
            }

            if(isAvailable){
                availableVehicles.add(v);
            }
        }

        return availableVehicles;
    }

    public List<Vehicle> getVehicles() {
        return vehicles;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public int getId() {
        return id;
    }

    public Location getLocation() {
        return location;
    }


}
