package com.isothermal.model;

public class Location {
    private String address;
    private String city;
    private Long pincode;
    private String Country;
    public Location(String address, String city, Long pincode, String country) {
        this.address = address;
        this.city = city;
        this.pincode = pincode;
        Country = country;
    }
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public String getCity() {
        return city;
    }
    public void setCity(String city) {
        this.city = city;
    }
    public Long getPincode() {
        return pincode;
    }
    public void setPincode(Long pincode) {
        this.pincode = pincode;
    }
    public String getCountry() {
        return Country;
    }
    public void setCountry(String country) {
        Country = country;
    }
}
