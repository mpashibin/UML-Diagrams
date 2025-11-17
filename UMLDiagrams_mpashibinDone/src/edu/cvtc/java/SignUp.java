package edu.cvtc.java;

// Author: Mady Pashibin
// Date: 2/9/24
// Purpose: Create a Java project using our UML Diagram
public class SignUp {

    // Attributes
    private Customer customer;
    private Service[] services;

    // Default Constructor

    public SignUp() {
        customer = null;
        services = null;
    }

    // Methods
    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Service[] getServices() {
        return services;
    }

    public void setServices(Service[] services) {
        this.services = services;
    }

}
