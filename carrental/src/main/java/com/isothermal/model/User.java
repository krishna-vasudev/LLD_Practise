package com.isothermal.model;

import java.util.UUID;

public class User {
    private String id;
    private String userName;
    private String drivingLicense;
    public User(String userName, String drivingLicense) {
        this.id=UUID.randomUUID().toString();
        this.userName = userName;
        this.drivingLicense = drivingLicense;
    }
    public String getId() {
        return id;
    }
    public String getUserName() {
        return userName;
    }
    public String getDrivingLicense() {
        return drivingLicense;
    }




}
