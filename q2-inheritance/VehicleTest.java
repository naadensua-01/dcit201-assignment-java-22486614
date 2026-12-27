// Name: Naa Densua Otoo Nartey
// Student ID: 22486614
// Question: 2

public class VehicleTest {
  public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 3.00, "Madina - Circle"),
            new Taxi("GT-5678-23", 10.00, true),
            new IntercityBus("AS-2468-22", 45, 20.00, "STC"),
            new VipBus("GW-1357-25", 30, 20.00, "VIP Transport", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n%n", v.calculateFare(20));
        }

        // A taxi without A/C pays the normal fare
        Taxi plainTaxi = new Taxi("GE-1111-21", 10.00, false);
        System.out.println(plainTaxi.getDetails());
        System.out.printf("Fare for 20 km: GHS %.2f%n%n", plainTaxi.calculateFare(20));

        IntercityBus bus = (IntercityBus) vehicles[2];
        System.out.println("Company: " + bus.getCompany());
        System.out.println("Registration: " + bus.getRegistrationNumber());
        System.out.println("Capacity: " + bus.getCapacity());
    }
}
