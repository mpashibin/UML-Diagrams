package edu.cvtc.java;

// Author: Mady Pashibin
// Date: 2/9/24
// Purpose: Create a Java project using our UML Diagram

public class Customer {

    // Attributes
    private short customerID;
    private String firstName;
    private String lastName;
    private String address;
    private String email;
    private String phoneNumber;

    // Default Constructor

    public Customer() {
        customerID = 0;
        firstName = "";
        lastName = "";
        address = "";
        email = "";
        phoneNumber = "";
    }

    // Methods

    public short getCustomerID() {
        return customerID;
    }

    public void setCustomerID(short customerID) {
        this.customerID = customerID;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

}
