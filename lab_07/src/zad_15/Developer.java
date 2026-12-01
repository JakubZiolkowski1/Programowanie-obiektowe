package zad_15;

public class Developer extends Employee{

    @Override
    public double calculateSalary() {
        return getBaseSalary() + 2000;
    }
}
