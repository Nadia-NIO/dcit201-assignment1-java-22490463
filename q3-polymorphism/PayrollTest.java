//Name: Ibrahim Nadia Olabimpe
//Student ID: 22490463
//Question: 3 - Polymorphism


/*
 * Name: [Your Full Name]
 * Student ID: [Your Student ID]
 * Question: 3 - Polymorphism
 */

public class PayrollTest {
    public static void main(String[] args) {

        Employee[] staff = {
                new Employee("Ama", "ST001", 3000),
                new HourlyEmployee("Kofi", "ST002", 20, 170),
                new CommissionEmployee("Abena", "ST003", 2000, 10000, 0.05),
                new Intern("Yaw", "ST004")
        };

        for (Employee employee : staff) {
            System.out.println(employee);
            System.out.println(Payroll.describe(employee));
            System.out.println("-------------------------");
        }

        System.out.printf("Total payroll: GHS %.2f%n",
                Payroll.totalPayroll(staff));

        System.out.printf("Default 10%% bonus for Ama: GHS %.2f%n",
                Payroll.calculateBonus(staff[0]));

        System.out.printf("20%% bonus for Ama: GHS %.2f%n",
                Payroll.calculateBonus(staff[0], 20));
    }
}
