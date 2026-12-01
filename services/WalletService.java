package services;

import exceptions.InsufficientBalanceException;
import exceptions.InvalidAmountException;
import exceptions.WalletNotFoundException;

import models.Transaction;
import models.User;
import wallets.AbstractWallet;
import wallets.PremiumWallet;
import wallets.StandardWallet;

import java.util.*;


public class WalletService {

    private final Map<String , User> users = new HashMap<>();

    private User getVerifiedUser(String userID) throws WalletNotFoundException{
        User user = users.get(userID);

        if(user == null || user.getWallet()==null) throw new  WalletNotFoundException("User or wallet not found for ID: " + userID);
        return user;
    }

    public void createUserAndWallet(String userID, String name, String phoneNumber, String walletType) throws IllegalArgumentException{
        if(users.containsKey(userID)) throw  new IllegalArgumentException("User ID already exists: " + userID);

        User user = new User(userID , name , phoneNumber);
        String walletID = "WLT-"+userID;
        AbstractWallet wallet;

        if(walletType.equalsIgnoreCase("standard")){
            wallet = new StandardWallet(walletID);
        } else if (walletType.equalsIgnoreCase("premium")) {
            wallet = new PremiumWallet(walletID);
        } else {
            throw new IllegalArgumentException("Invalid wallet type. Choose STANDARD or PREMIUM.");
        }
        user.setWallet(wallet);
        users.put(userID , user);
    }

    public void addMoney(String userID , double amount) throws WalletNotFoundException, InvalidAmountException{
        User user = getVerifiedUser(userID);
        user.getWallet().deposit(amount, "Added funds to wallet");
    }

    public void makePayment(String userId, String merchantName, double amount) throws WalletNotFoundException, InvalidAmountException, InsufficientBalanceException {
        User user = getVerifiedUser(userId);
        user.getWallet().withdraw(amount,"Payment to "+merchantName);
    }

    public void transferFunds(String senderId, String receiverId, double amount) throws WalletNotFoundException, InvalidAmountException, InsufficientBalanceException{
        if(senderId.equalsIgnoreCase(receiverId)) throw new InvalidAmountException("Cannot transfer funds to the same wallet.");
        User sender = getVerifiedUser(senderId);
        User receiver = getVerifiedUser(receiverId);

        sender.getWallet().withdraw(amount , Transaction.TransactionType.TRANSFER_OUT , "Transfer to "+ receiver.getName()+"( "+ receiverId+" )");
        receiver.getWallet().deposit(amount , Transaction.TransactionType.TRANSFER_IN, "Transferred by"+ sender.getName()+ "( "+ senderId+" )");

    }

    public double getBalance(String userID) throws WalletNotFoundException{
        User user = getVerifiedUser(userID);
        return user.getWallet().getBalance();
    }

    public List<Transaction> getTransactionHistory(String userID) throws WalletNotFoundException{
        return getVerifiedUser(userID).getWallet().getTransactionHistory();
    }
}
