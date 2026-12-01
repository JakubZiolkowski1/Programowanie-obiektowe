package zad_13;

public class Account {

    private double balance; // Hermetyzacja - pole balance powinno być prywatne żeby nie dało się go zmienić z zewnątrz
    private String owner; // owner nie moze byc statyczny bo odnosi sie do danej instancji klasy Account

    public Account(
            String owner,
            double balance
    ) {
        this.owner = owner; // trzeba użyć this żeby odróżnić zmienne na klasie od lokalnych
        this.balance = balance;
    }

    public void deposit( // deposit nie powinno być statyczne
            double amount
    ) {
        balance += amount;
    }
}