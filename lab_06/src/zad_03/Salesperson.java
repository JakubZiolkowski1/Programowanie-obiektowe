package zad_03;

public class Salesperson extends Employee{
    @Override
    public double calculateSalary() {
        return baseSalary * 5;
    }
}
