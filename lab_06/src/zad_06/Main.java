package zad_06;

import zad_04.Invoice;
import zad_05.Report;

public class Main {
    public static void main(String[] args) {
        Report report = new Report();
        Invoice invoice = new Invoice();

        report.printHeader();
        invoice.printHeader();
    }
}
