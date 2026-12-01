package zad_15;

public class Manager extends  Employee{

    @Override
    public double calculateSalary() {
        return getBaseSalary() + 3000;
    }
}
