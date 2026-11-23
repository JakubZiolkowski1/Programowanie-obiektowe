package zad_01_and_02;

public class Circle extends Shape{
    double radius;

    public Circle(double radius) {
        super("Koło");
        this.radius = radius;
        System.out.println("Konstruktor Circle");
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }
}
