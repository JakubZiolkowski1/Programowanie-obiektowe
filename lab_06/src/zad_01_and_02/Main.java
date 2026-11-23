package zad_01_and_02;

public class Main {
    public static void main(String[] args) {
        Shape[] shapes = {
                new Rectangle(4,6),
                new Triangle(3,8),
                new Circle(10)
        };

        for (Shape shape : shapes){
            shape.printInformation();
        }
    }
}
