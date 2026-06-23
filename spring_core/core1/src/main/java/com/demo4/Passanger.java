package com.demo4;

public class Passanger {
    private Vehicle vehicle;

    //ctr
    public Passanger() {
        System.out.println("Passanger object created");
    }

    //parameterized
    public Passanger(Vehicle vehicle) {
        this.vehicle = vehicle;
    }
    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }
    public void travel() {
        vehicle.move();
    }

}
