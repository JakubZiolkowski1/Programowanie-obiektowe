package zad_07;

public class C implements A, B{
    @Override
    public void hello() {
        A.super.hello();
    }
    // zad_07.C inherits unrelated defaults for hello() from types zad_07.A and zad_07.B

}
