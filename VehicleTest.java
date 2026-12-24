// Name: Esther Dankwah Boajoe
// Student ID: 22493519
// Question 2: Inheritance

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.0, "Circle - Madina"),
            new Taxi("GW-5678-23", 10.0, true),
            new IntercityBus("AS-2222-22", 50, 40.0, "STC"),
            new VipBus("GN-3333-24", 30, 60.0, "STC", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n", v.calculateFare(20));
        }
    }
}