package zad7;

public class Computer extends Device{
    int ramGb;

    public Computer(String manufacturer, int ramGb) {
        super(manufacturer);
        this.ramGb = ramGb;
    }

    public void showAvailableRam(){
        System.out.println("Available RAM: " + this.ramGb);
    }
}
