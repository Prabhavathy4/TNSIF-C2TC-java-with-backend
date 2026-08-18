package com.tnsif.oops.test;

public class Vehicle {
private String vehicleNumber;
private int speed;
// Constructor
public Vehicle(String vehicleNumber, int speed) {
this.vehicleNumber = vehicleNumber;
this.speed = speed;
}
// Getters
public String getVehicleNumber() {
return vehicleNumber;
}
public int getSpeed() {
return speed;
}
// Method to accelerate
public void accelerate(int increment) {
speed += increment;
}
public static void main(String args[]) {
	Vehicle v=new Vehicle("PY05BH1234", 180);
	System.out.println("Vehicle number: "+v.getVehicleNumber()+" speed: "+v.getSpeed());
}
}