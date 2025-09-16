package VehicleRentalSystem;

abstract class Vehicle {
    String name;
    Vehicle(String name) { 
    	this.name = name; 
    }
    abstract double calculateRent(int days);
}