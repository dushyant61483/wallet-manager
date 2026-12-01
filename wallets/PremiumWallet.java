package wallets;

public class PremiumWallet extends AbstractWallet{
    public PremiumWallet(String walletID){
        super(walletID);
    }

    @Override
    public double calculateFee(double amount){
        return 0.0;
    }

    @Override
    public double getMaxTransactionLimit(){
        return 100000.0;
    }
}
