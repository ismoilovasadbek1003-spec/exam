package uz.pdp.task1;

public class BankAccount {
    public static int balance = 0;

    public int getBalance() {
        return balance;
    }

    public void deposit(int sum){
        for (int i = 0; i < 1000; i++) {
            balance += sum;
        }
    }
    public void withdraw(int sum){
        for (int i = 0; i < 1000; i++) {
            balance -= sum;
        }
    }
}
