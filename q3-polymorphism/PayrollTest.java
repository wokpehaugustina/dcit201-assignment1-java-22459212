// Name: Augustina Wokpeh | Student ID: 22459212 | Question: 3
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Akosua Mensah", "ST001", 4500.00),
            new HourlyEmployee("Kojo Asare", "ST002", 25.00, 170),
            new CommissionEmployee("Esi Owusu", "ST003", 2000.00, 12000.00, 0.05),
            new Intern("Yaw Boateng", "ST004")
        };

        System.out.println("STAFF PAYROLL");
        for (Employee employee : staff) {
            System.out.println(employee);
        }

        System.out.printf("%nTotal payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("10%% bonus for %s: GHS %.2f%n",
                staff[2].getName(), Payroll.calculateBonus(staff[2]));
        System.out.printf("15%% bonus for %s: GHS %.2f%n",
                staff[2].getName(), Payroll.calculateBonus(staff[2], 15));

        System.out.println("\nEmployee descriptions:");
        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}
