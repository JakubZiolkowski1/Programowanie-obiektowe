package zad_02;

public class Main {
    public static void main(String[] args) {
        BankAccount account1 = new BankAccount("Ja", 1000);
        BankAccount account2 = new BankAccount("Nie ja", 2000);

        BankAccount.Transaction transaction1 = account1.new Transaction("GPU", 1);
        BankAccount.Transaction transaction2 = account2.new Transaction("RAM", 2);

        transaction1.print();
        transaction2.print();
    }
}
