package zad4;

public class Main {
    public static void main(String[] args) {
        Employee[] employees = {
                new Developer(),
                new Manager(),
                new Tester(),
                new Employee()
        };

        for (Employee employee : employees) {
            System.out.println(employee.calculateSalary());
        }
    }
}
