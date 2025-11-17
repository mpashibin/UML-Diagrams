package edu.cvtc.java;

// Author: Mady Pashibin
// Date: 2/9/24
// Purpose: Create a Java project using our UML Diagram
public class Service {

    // Attributes
    private String serviceName;
    private String description;
    private double cost;

    // Default Constructor

    public Service() {
        serviceName = "";
        description = "";
        cost = 0.0;
    }

    // Methods

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

}
