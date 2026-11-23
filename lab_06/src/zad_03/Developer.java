package zad_03;

public class Developer extends Employee{
    @Override
    public double calculateSalary() {
        return baseSalary * 10;
    }
}
