package pract13;

import java.util.StringTokenizer;

public class Address {
    private String country;
    private String region;
    private String city;
    private String street;
    private String house;
    private String building;
    private String apartment;

    public Address() {}

    public Address(String country, String region, String city, String street,
                   String house, String building, String apartment) {
        this.country = country;
        this.region = region;
        this.city = city;
        this.street = street;
        this.house = house;
        this.building = building;
        this.apartment = apartment;
    }

    public static Address parseWithStringTokenizer(String addressStr) {
        Address addr = new Address();
        StringTokenizer st = new StringTokenizer(addressStr, ",.;");
        if (st.countTokens() >= 7) {
            addr.country   = st.nextToken().trim();
            addr.region    = st.nextToken().trim();
            addr.city      = st.nextToken().trim();
            addr.street    = st.nextToken().trim();
            addr.house     = st.nextToken().trim();
            addr.building  = st.nextToken().trim();
            addr.apartment = st.nextToken().trim();
        }
        return addr;
    }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getStreet() { return street; }
    public void setStreet(String street) { this.street = street; }
    public String getHouse() { return house; }
    public void setHouse(String house) { this.house = house; }
    public String getBuilding() { return building; }
    public void setBuilding(String building) { this.building = building; }
    public String getApartment() { return apartment; }
    public void setApartment(String apartment) { this.apartment = apartment; }
    @Override
    public String toString() {
        return "country " + country +
                ", region " + region +
                ", city " + city +
                ", street " + street +
                ", house " + house +
                ", building " + building +
                ", apartment " + apartment;
    }
}