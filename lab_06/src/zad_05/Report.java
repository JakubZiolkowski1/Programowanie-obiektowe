package zad_05;

import zad_04.Printable;

public class Report implements Printable, Exportable, Savable {

    @Override
    public void export() {
        System.out.println("Exporting");
    }

    @Override
    public void print() {
        System.out.println("Printing");
    }

    @Override
    public void save() {
        System.out.println("Saving");
    }
}
