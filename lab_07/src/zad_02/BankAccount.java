package zad_02;

public class BankAccount {
    private String owner;
    private double balance;

    public BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }

    public class Transaction {
        private String description;
        private int amount;

        public Transaction(String description, int amount) {
            this.description = description;
            this.amount = amount;
        }

        public void print(){
            System.out.println("Transaction description "+description);
            System.out.println("Amount: "+amount);
            System.out.println("Owner: "+owner);
        }
    }
}
