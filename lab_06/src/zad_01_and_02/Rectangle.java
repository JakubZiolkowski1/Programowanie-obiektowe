package zad_01_and_02;

public class Rectangle extends Shape{
    double width;
    double heigth;

    public Rectangle(double width, double heigth) {
        super("Prostokat");
        this.width = width;
        this.heigth = heigth;
        System.out.println("Konstruktor Rectangle");
    }

    @Override
    public double area() {
        return width * heigth;
    }
}
