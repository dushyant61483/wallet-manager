package wallets;

import exceptions.InsufficientBalanceException;
import exceptions.InvalidAmountException;
import models.Transaction;
import models.Transaction.TransactionStatus;
import models.Transaction.TransactionType;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public abstract class AbstractWallet {
    private final String walletID;
    private double balance;
    private final List<Transaction> transactionHistory;

    public AbstractWallet(String walletID){
        this.walletID = walletID;
        this.balance = 0.0;
        this.transactionHistory = new ArrayList<>();
    }

    public abstract double calculateFee(double amount);
    public abstract double getMaxTransactionLimit();

    public void deposit(double amount, String description ) throws InvalidAmountException {
        deposit(amount, TransactionType.CREDIT, description);
    }

    public void deposit(double amount , TransactionType type, String description) throws InvalidAmountException {
            if (amount <= 0) throw new InvalidAmountException("The Depositing Amount should be greater than 'zero'.");
            this.balance += amount;
            this.transactionHistory.add(
                    new Transaction(amount, type, TransactionStatus.SUCCESS , description)
            );
    }

    public void withdraw(double amount , String description) throws  InsufficientBalanceException , InvalidAmountException{
        withdraw(amount, TransactionType.DEBIT , description);
    }

    public void withdraw(double amount , TransactionType type, String description) throws InvalidAmountException , InsufficientBalanceException {
        if (amount <= 0) throw new InvalidAmountException("The Withdrawing Amount should be greater than 'zero'");
        if (amount > getMaxTransactionLimit())
            throw new InvalidAmountException("Amount exceeds single transaction limit of ₹" + getMaxTransactionLimit());

        double fee = calculateFee(amount);
        double totalDeduction = amount + fee;
        if (totalDeduction > this.balance) {
            this.transactionHistory.add(
                    new Transaction(totalDeduction, type, TransactionStatus.FAILED, description)
            );
            throw new InsufficientBalanceException("The total amount is exceeding the current balance amount");
        } else {
            this.balance -= totalDeduction;
            this.transactionHistory.add(
                    new Transaction(amount, type, TransactionStatus.SUCCESS, description + (fee > 0 ? String.format(" (incl. ₹%.2f fee)", fee) : ""))
            );
        }
    }

    public String getWalletID(){
        return walletID;
    }

    public double getBalance(){
        return balance;
    }

    public List<Transaction> getTransactionHistory(){
        return Collections.unmodifiableList(transactionHistory);
    }
}
