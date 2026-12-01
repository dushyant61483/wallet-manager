package models;
import wallets.AbstractWallet;

public class User {
    private final String userId;
    private String name;
    private String phoneNumber;
    private AbstractWallet wallet;

    public User(String userId, String name, String phoneNumber) {
        this.userId = userId;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.wallet = null;
    }
    public String getUserId() {
        return userId;
    }
    public String getName() {
        return name;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public AbstractWallet getWallet() {
        return wallet;
    }

    public void setWallet(AbstractWallet wallet) {
        this.wallet = wallet;
    }

    @Override
    public String toString() {
        return "UserId: " + userId + ", Name: " + name + ", Phone Number: " + phoneNumber;
    }
}
