package zad_01_and_02;

public abstract class Shape {
    private String name;

    public Shape(String name) {
        this.name = name;
        System.out.println("Konstruktor Shape");
    }

    public abstract double area();
    public  String getName() {
        return this.name;
    };

    public void printInformation() {
        System.out.println(name);
        System.out.println(area());
        System.out.println();
    }
}
