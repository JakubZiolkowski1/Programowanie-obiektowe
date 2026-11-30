package zad_01;

public class Computer {
    private String model;

    public Computer(String model) {
        this.model = model;
    }

    public static class Specifications {
        private int ramGb;
        private int diskGB;
        private String processor;

        public Specifications(int ramGb, int diskGB, String processor) {
            this.ramGb = ramGb;
            this.diskGB = diskGB;
            this.processor = processor;
        }

        public void print() {
            System.out.println("Specifications");
            System.out.println("Ram: "+ramGb+"GB");
            System.out.println("Disk: "+diskGB+"GB");
            System.out.println("Processor: "+processor);
//            System.out.println(model); java: non-static variable model cannot be referenced from a static context
            // Klasa wewnetrzna jest statyczna i nie ma dostepu do pól instancyjnych Computera
        }
    }
}
