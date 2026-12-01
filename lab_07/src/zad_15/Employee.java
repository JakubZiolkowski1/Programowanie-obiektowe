package zad_15;

public abstract class Employee {
    private final double baseSalary = 5000;

    public double getBaseSalary() {
        return baseSalary;
    }

    public abstract double calculateSalary();
}
