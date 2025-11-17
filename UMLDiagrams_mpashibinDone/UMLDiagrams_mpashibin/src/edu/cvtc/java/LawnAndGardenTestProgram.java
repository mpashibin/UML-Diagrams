package edu.cvtc.java;

// Author: Mady Pashibin
// Date: 2/9/24
// Purpose: Create a Java project using our UML Diagram

public class LawnAndGardenTestProgram {

    // Driver

    public static void main(String[] args) {

        // Declare Objects
        // Customer Objects

        Customer joe = new Customer();
        Customer jane = new Customer();
        Customer bob = new Customer();
        Customer janelle = new Customer();

        // Service Objects

        Service hedgeCutting = new Service();
        Service mowing = new Service();
        Service planting = new Service();
        Service weedKilling = new Service();

        // SignUp Objects

        SignupSheet joeList = new SignupSheet();
        SignupSheet janeList = new SignupSheet();
        SignupSheet bobList = new SignupSheet();
        SignupSheet janelleList = new SignupSheet();

        // End of Object Declaration

        // Fill Customer Information

        joe.setFirstName("Joe");
        joe.setLastName("Smith");
        joe.setAddress("123 Main Street");
        joe.setPhoneNumber("(715) 555-1111");

        jane.setFirstName("Jane");
        jane.setLastName("Doe");
        jane.setAddress("456 Main Street");
        jane.setPhoneNumber("(715) 555-2222");

        bob.setFirstName("Bob");
        bob.setLastName("Jones");
        bob.setAddress("789 Main Street");
        bob.setPhoneNumber("(715) 555-3333");

        janelle.setFirstName("Janelle");
        janelle.setLastName("Johnson");
        janelle.setAddress("321 Main Street");
        janelle.setPhoneNumber("(715) 555-4444");

        // Service Information

        hedgeCutting.setServiceName("Hedge Cutting");
        hedgeCutting.setDescription("We will trim and cut your hedges for you!");
        hedgeCutting.setCost(20.0);

        mowing.setServiceName("Lawn Mowing");
        mowing.setDescription("We will cut and trim your entire lawn while you golf.");
        mowing.setCost(15.0);

        planting.setServiceName("Flower Planting");
        planting.setDescription("Every flower you desire will be planted in your yard.");
        planting.setCost(40.0);

        weedKilling.setServiceName("Weed Killing");
        weedKilling.setDescription("We will rid your lawn and flowerbeds of nasty weeds.");
        weedKilling.setCost(30.0);

        // Set service arrays for each customer

        Service[] joeServices = {hedgeCutting};
        Service[] janeServices = {hedgeCutting, mowing, planting};
        Service[] bobServices = {hedgeCutting, mowing, planting, weedKilling};
        Service[] janelleServices = {};

        // Fill signup sheet objects

        joeList.setCustomer(joe);
        joeList.setServices(joeServices);

        janeList.setCustomer(jane);
        janeList.setServices(janeServices);

        bobList.setCustomer(bob);
        bobList.setServices(bobServices);

        janelleList.setCustomer(janelle);
        janelleList.setServices(janelleServices);

        // Create a signup sheet array for looping

        SignupSheet[] signupSheets = {joeList, janeList, bobList, janelleList};

        for (int j = 0; j < signupSheets.length; j++) {

            // Display customer information

            System.out.println("-----Customer-----");
            System.out.println("Customer Name: " + signupSheets[j].getCustomer().getFirstName() + " " + signupSheets[j].getCustomer().getLastName());
            System.out.println("Address: " + signupSheets[j].getCustomer().getAddress());
            System.out.println("Phone Number: " + signupSheets[j].getCustomer().getPhoneNumber());
            System.out.println(" ");

            // Display a list of the ordered services for a customer

            System.out.println("-----Services-----");

            for (int i = 0; i < signupSheets[j].getServices().length; i++) {
                System.out.println("Service Name: " + signupSheets[j].getServices()[i].getServiceName());
                System.out.println("Service Description: " + signupSheets[j].getServices()[i].getDescription());
                System.out.println("Service Cost: $" + signupSheets[j].getServices()[i].getCost());
                System.out.println(" ");
            }
        }

    }

}
