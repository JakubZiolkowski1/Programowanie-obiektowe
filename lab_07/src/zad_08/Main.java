package zad_08;

public class Main {
    public static void main(String[] args) {
        Button button = new Button();

        button.setClickListener(new ClickListener() {
            @Override
            public void onClick() {
                System.out.println("onClick");
            }
        });

        button.click();
    }
}
