package zad_11;

public class Car {
    private final Engine engine;
    private final Gearbox gearbox;

    public Car(){
        engine = new Engine();
        gearbox = new Gearbox();
    }

    public void start(){
        engine.start();
        System.out.println("Car is started");
    }
}
