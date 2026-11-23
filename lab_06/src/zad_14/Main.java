package zad_14;

import zad_13.ReportService;

public class Main {
    public static void main(String[] args) {
        ReportService reportService1 = new ReportService(new DatabaseStorage());
        reportService1.generateReport();

        ReportService reportService2 = new ReportService(new ConsoleStorage());
        reportService2.generateReport();

        ReportService reportService3 = new ReportService(new FileStorage());
        reportService3.generateReport();
    }
}
