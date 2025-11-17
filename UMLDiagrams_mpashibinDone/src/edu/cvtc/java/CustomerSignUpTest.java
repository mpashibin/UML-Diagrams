package edu.cvtc.java;

// Author: Mady Pashibin
// Date: 2/9/24
// Purpose: Create a Java project using our UML Diagram

public class CustomerSignUpTest {

    // Driver

    public static void main(String[] args) {

        // Declare Objects
        // Customer Objects

        Customer mady = new Customer();
        Customer devon = new Customer();
        Customer mike = new Customer();
        Customer josh = new Customer();
        Customer abby = new Customer();

        // Service Objects

        Service hedgeCutting = new Service();
        Service mowing = new Service();
        Service planting = new Service();
        Service weedKilling = new Service();

        // SignUp Objects

        SignUp madyList = new SignUp();
        SignUp devonList = new SignUp();
        SignUp mikeList = new SignUp();
        SignUp joshList = new SignUp();
        SignUp abbyList = new SignUp();

        // End of Object Declaration

        // Fill Customer Information

        mady.setCustomerID(1);
        mady.setFirstName("Mady");
        mady.setLastName("Pashibin");
        mady.setAddress("123 Main Street");
        mady.setEmail("mpashibin@student.cvtc.edu");
        mady.setPhoneNumber("715-800-1706");

        devon.setCustomerID(2);
        devon.setFirstName("Devon");
        devon.setLastName("Bois");
        devon.setAddress("123 South Street");
        devon.setEmail("dbois@student.cvtc.edu");
        devon.setPhoneNumber("715-800-1705");

        mike.setCustomerID(3);
        mike.setFirstName("Mike");
        mike.setLastName("Souffle");
        mike.setAddress("123 North Street");
        mike.setEmail("msouffle@student.cvtc.edu");
        mike.setPhoneNumber("715-800-1704");

        josh.setCustomerID(4);
        josh.setFirstName("Josh");
        josh.setLastName("Kuzko");
        josh.setAddress("123 East Street");
        josh.setEmail("jkuzko@student.cvtc.edu");
        josh.setPhoneNumber("715-800-1703");

        abby.setCustomerID(5);
        abby.setFirstName("Abby");
        abby.setLastName("Johnson");
        abby.setAddress("123 West Street");
        abby.setEmail("ajohnson@student.cvtc.edu");
        abby.setPhoneNumber("715-800-1702");

        // Service Information

        hedgeCutting.setServiceName("Hedge Cutting");
        hedgeCutting.setDescription("Cutting hedges and shrubs.");
        hedgeCutting.setCost(50.0);

        mowing.setServiceName("Mowing");
        mowing.setDescription("Mowing your yard and trimming around trees.");
        mowing.setCost(70.0);

        planting.setServiceName("Planting");
        planting.setDescription("Planting flowers, trees, shrubs, or other plants.");
        planting.setCost(100.0);

        weedKilling.setServiceName("Weed Killing");
        weedKilling.setDescription("Killing weeds.");
        weedKilling.setCost(30.0);

        // Set services for each customer

        Service[] madyServices = {planting, mowing};
        Service[] devonServices = {weedKilling};
        Service[] mikeServices = {hedgeCutting, planting, mowing};
        Service[] joshServices = {planting};
        Service[] abbyServices = {hedgeCutting, mowing, planting, weedKilling};

        // Fill SignUp Objects

        madyList.setCustomer(mady);
        madyList.setServices(madyServices);

        devonList.setCustomer(devon);
        devonList.setServices(devonServices);

        mikeList.setCustomer(mike);
        mikeList.setServices(mikeServices);

        joshList.setCustomer(josh);
        joshList.setServices(joshServices);

        abbyList.setCustomer(abby);
        abbyList.setServices(abbyServices);





    }

}
