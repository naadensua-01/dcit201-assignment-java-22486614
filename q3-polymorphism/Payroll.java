// Name: Naa Densua Otoo Nartey
// Student ID: 22486614
// Question: 3

public class Payroll {
  public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee e : staff) {
            total += e.calculatePay();
        }
        return total;
    }

    // Bonus of 10% of pay
    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10);
    }

    // Bonus of any percentage of pay
    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return h.getName() + " worked " + h.getHoursWorked() + " hours.";
        } else if (e instanceof CommissionEmployee c) {
            return c.getName() + " sold goods worth GHS " + c.getSalesTotal() + ".";
        } else {
            return e.getName() + " is on a fixed amount.";
        }
    }
}
