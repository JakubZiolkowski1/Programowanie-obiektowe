package zad12;

public class Employee {
    private final String name;
    private double salary = 0.0;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public void work(){
        System.out.println(this.getName() + " is working");
    }

    @Override
    public String toString(){
        return "Employee " + this.name;
    }
}
