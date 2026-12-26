// Name: Augustina Wokpeh | Student ID: 22459212 | Question: 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.00, "Madina - Legon"),
            new Taxi("GR-5678-24", 10.00, true),
            new IntercityBus("AS-2468-25", 50, 25.00, "STC"),
            new VipBus("GT-1357-25", 35, 40.00, "VIP Jeoun", true)
        };

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n%n", vehicle.calculateFare(20));
        }
    }
}
