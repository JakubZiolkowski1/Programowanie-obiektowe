package zad_09;

public class Main {
    public static void main(String[] args) {
        Task task = new Task() {
            private int counter;

            @Override
            public void execute() {
                this.counter++;
                System.out.println("Count: "+counter);
            }
        };

        for (int i = 0; i < 5; i++){
            task.execute();
        }
    }
}
