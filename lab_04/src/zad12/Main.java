package zad12;

public class Main {
    public static void main(String[] args) {
        Developer developer = new Developer("Mariusz", 10000, "Spring Boot");
        developer.work();

        Manager manager = new Manager("Jensen", 12000);
        manager.work();
    }
}
