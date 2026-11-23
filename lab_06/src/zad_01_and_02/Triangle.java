package zad_01_and_02;

public class Triangle extends Shape{
    double base;
    double height;

    public Triangle(double base, double height) {
        super("Trojkat");
        this.base = base;
        this.height = height;
        System.out.println("Konstruktor Triangle");
    }

    @Override
    public double area() {
        return 0.5 * base * height;
    }
}
