package VehicleRentalSystem;

class Bike extends Vehicle {
    Bike(String name) {
    	super(name);
    }
    double calculateRent(int days) { 
    	return days * 300;
    }
}