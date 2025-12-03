package Exe4;

public class Address {
    private String street;
    private String city;
    private String zipCode;

    // Construtor garante que o objeto nasça válido
    public Address(String street, String city, String zipCode) {
        this.street = street;
        this.city = city;
        this.zipCode = zipCode;
    }

    public String getStreet() { return street; }
    public String getCity() { return city; }
    public String getZipCode() { return zipCode; }

    @Override
    public String toString() {
        return street + ", " + city + " - " + zipCode;
    }
}