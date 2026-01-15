package dsa;

import Bank.Exception.InvalidAmountException;

public class Account {
    private int balance;

    public int AccountIsEmpty() {
        return balance;
    }
    public int getBalance() {
        return balance;
    }

    public void deposit(int amount) {
        if (amount < 0) {
        throw new InvalidAmountException("Invalid amount");
        }
        balance += amount;
    }
}
