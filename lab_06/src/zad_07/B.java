package zad_07;

public interface B {
    default void hello() {
        System.out.println("Hello B");
    }
}
