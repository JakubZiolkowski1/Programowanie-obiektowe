package zad_13;

import zad_14.Storage;

public class ReportService {
    private final Storage storage;

    // Czy ReportService IS-A Database? Nie
    //Dlaczego dziedziczenie zostało użyte wyłącznie jako sposób ponownego wykorzystania kodu?
    // Żeby uzyskać dostęp do metody save

    public ReportService(Storage storage) {
        this.storage = storage;
    }

    public void generateReport() {
        String report = "Raport";
        this.storage.save(report);
    }
}