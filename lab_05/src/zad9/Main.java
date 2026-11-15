package zad9;

public class Main {
    public static void main(String[] args) {
        Parent object = new Child();
        System.out.println(object.value); // Parent
        System.out.println(object.getValue()); // Child
        // Pola są rozstrzygane w czasie kompilacji
        // Metody są rozstrzygane w czasie uruchomienia
    }
}
