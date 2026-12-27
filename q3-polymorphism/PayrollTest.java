// Name: Naa Densua Otoo Nartey
// Student ID: 22486614
// Question: 3

public class PayrollTest {
 public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Akua Owusu", "S001", 4000),
            new HourlyEmployee("Kwame Asare", "H002", 20, 170),
            new CommissionEmployee("Efua Sackey", "C003", 1500, 10000, 0.05),
            new Intern("Yaw Darko", "I004")
        };

        System.out.println("--- Staff ---");
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("%nTotal payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        System.out.println("\n--- Bonus for " + staff[0].getName() + " (" + staff[0].getStaffId() + ") ---");
        System.out.printf("Default 10%%: GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("15%%: GHS %.2f%n", Payroll.calculateBonus(staff[0], 15));

        System.out.println("\n--- Descriptions ---");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }

        // An hourly worker with 160 hours or fewer gets no extra rate
        System.out.println("\n--- No overtime ---");
        System.out.println(new HourlyEmployee("Abena Ofori", "H005", 20, 100));
    } 
}
