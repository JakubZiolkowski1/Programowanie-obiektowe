package zad_15;

public class Main {
    public static void main(String[] args) {
        Employee[] employees = {new Developer(), new Developer(), new Manager()};

        for (Employee employee : employees) {
            System.out.println(employee.calculateSalary());

        }
    }

    public static double calculate(
            Employee employee
    ) {
        return employee.calculateSalary();
    }
}
