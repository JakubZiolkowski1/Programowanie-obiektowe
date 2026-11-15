package zad12;

public class Manager extends Employee{
    public Manager(String name, double salary) {
        super(name, salary);
    }

    @Override
    public double getSalary(){
        return super.getSalary() + 5000;
    }
}
