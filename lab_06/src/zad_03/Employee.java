package zad_03;

public abstract class Employee {
    String name;
    double baseSalary = 4806.00;

    public abstract double calculateSalary();

    public void printPayslip() {
        System.out.println(calculateSalary());
    }
}
