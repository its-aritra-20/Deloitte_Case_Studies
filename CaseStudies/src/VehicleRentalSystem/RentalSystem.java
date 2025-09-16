package VehicleRentalSystem;

public class RentalSystem {
    public static void main(String[] args) {
        Vehicle v1 = new Car("Sedan");
        Vehicle v2 = new Bike("Honda");
        System.out.println(v1.name + " Rent: " + v1.calculateRent(3));
        System.out.println(v2.name + " Rent: " + v2.calculateRent(3));
    }
}