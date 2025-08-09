package com.isothermal;


import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.isothermal.model.Car;
import com.isothermal.model.Location;
import com.isothermal.model.PaymentMethod;
import com.isothermal.model.Reservation;
import com.isothermal.model.ReservationStatus;
import com.isothermal.model.Store;
import com.isothermal.model.User;
import com.isothermal.model.Vehicle;
import com.isothermal.model.VehicleStatus;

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
        Vehicle vehicle1=new Car(1L, "TG56798", "Ford", "567", "789", VehicleStatus.ACTIVE, 4, 35, 350, 10000L);
        Location location1=new Location("Masjid Banda Road","Hyderabad",500084L,"India");
        Store store1=new Store(new ArrayList<>(), new ArrayList<>(), 0, location1);
        User user1=new User("ramesh", "FGT899006");
        List<Store>stores=new ArrayList<>();
        List<Location>locations=new ArrayList<>();
        List<Vehicle>vehicles=new ArrayList<>();
        List<User>users=new ArrayList<>();

        stores.add(store1);
        vehicles.add(vehicle1);
        locations.add(location1);
        users.add(user1);

        RentalSystem rentalSystem=new RentalSystem(new ArrayList<>(),new ArrayList<>(),new ArrayList<>());

        store1.addVehicles(vehicles);
        rentalSystem.addLocations(locations);
        rentalSystem.addUsers(users);
        rentalSystem.addStores(stores);


        LocalDate fromDate1 = LocalDate.of(2025, 8, 3);
        Date fromDate2 = Date.from(fromDate1.atStartOfDay(ZoneId.systemDefault()).toInstant());

        LocalDate toDate1 = LocalDate.of(2025, 8, 7);
        Date toDate2 = Date.from(toDate1.atStartOfDay(ZoneId.systemDefault()).toInstant());
        Reservation reservation=store1.createReservation(vehicle1,user1,fromDate2,toDate2,ReservationStatus.INPROGRESS);
        reservation.getBill().payBill(PaymentMethod.CREDIT_CARD);
        System.out.println("-------------------------------------------------------------------");
        System.out.println(reservation);

        List<Vehicle>avialableVehicles=rentalSystem.filterAvailableVehiclesInStore(store1, fromDate2, toDate2);
        System.out.println(avialableVehicles);
        store1.completeReservation(reservation.getId());
        avialableVehicles=rentalSystem.filterAvailableVehiclesInStore(store1, fromDate2, toDate2);
        System.out.println(avialableVehicles);
    }
}
