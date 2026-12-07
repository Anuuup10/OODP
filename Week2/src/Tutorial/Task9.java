
package Tutorial;

abstract class Employees {

    String name;
    int employeeId;

    Employees(String name, int employeeId) {
        this.name = name;
        this.employeeId = employeeId;
    }

    abstract double calculateSalary();

    void getDetails() {
        System.out.println("Employee Name: " + name);
        System.out.println("Employee Id: " + employeeId);
        System.out.println("Salary: " + calculateSalary());
    }
}

class FullTimeEmployee extends Employees {

    double monthlySalary;

    FullTimeEmployee(String name, int employeeId, double monthlySalary) {
        super(name, employeeId);
        this.monthlySalary = monthlySalary;
    }

    @Override
    double calculateSalary() {
        return monthlySalary;
    }
}

class PartTimeEmployee extends Employees {

    double hourlyWage;
    int hoursWorked;

    PartTimeEmployee(String name, int employeeId,
                     double hourlyWage, int hoursWorked) {
        super(name, employeeId);
        this.hourlyWage = hourlyWage;
        this.hoursWorked = hoursWorked;
    }

    @Override
    double calculateSalary() {
        return hourlyWage * hoursWorked;
    }
}

public class Task9 {

    public static void main(String[] args) {

        FullTimeEmployee emp1 =
                new FullTimeEmployee("Ram", 101, 50000);

        PartTimeEmployee emp2 =
                new PartTimeEmployee("Shyam", 102, 500, 80);

        System.out.println("Full-Time Employee Details:");
        emp1.getDetails();

        System.out.println("\nPart-Time Employee Details:");
        emp2.getDetails();
    }
}
