package VehicleRentalSystem;

class Car extends Vehicle {
    Car(String name) {
    	super(name);
    }
    double calculateRent(int days) { 
    	return days * 1000; 
    }
}