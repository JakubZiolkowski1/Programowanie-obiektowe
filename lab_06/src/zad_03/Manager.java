package zad_03;

public class Manager extends Employee {
    @Override
    public double calculateSalary() {
        return baseSalary * 20;
    }
}
