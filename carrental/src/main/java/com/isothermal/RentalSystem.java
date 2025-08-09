package com.isothermal;

import java.util.Date;
import java.util.List;

import com.isothermal.model.Location;
import com.isothermal.model.Store;
import com.isothermal.model.User;
import com.isothermal.model.Vehicle;

public class RentalSystem {
    private List<User>users;
    private List<Store>stores;
    private List<Location>locations;

    public void addStores(List<Store>stores){
        this.stores.addAll(stores);
    }

    public RentalSystem(List<User> users, List<Store> stores, List<Location> locations) {
        this.users = users;
        this.stores = stores;
        this.locations = locations;
    }

    public void addUsers(List<User>users){
        this.users.addAll(users);
    }

    public void addLocations(List<Location>locations){
        this.locations.addAll(locations);
    }

    public List<Store> filterStoresByLocation(Long pincode){
        return this.stores.stream().filter(s->s.getLocation().getPincode()==pincode).toList();
    }

    public List<Vehicle> filterAvailableVehiclesInStore(Store store,Date fromDate,Date toDate){
        return store.filterAvailableVehicles(fromDate, toDate);
    }
}
