package zad_05;

import zad_04.Printable;

public class Main {
    public static void main(String[] args) {
        Report report = new Report();
        Printable printable = report;
        Exportable exportable = report;
        Savable savable = report;

        report.print();
        report.export();
        report.save();

        printable.print();
        exportable.export();
        savable.save();
    }
}
