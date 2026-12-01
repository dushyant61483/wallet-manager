package wallets;

public class StandardWallet extends AbstractWallet{
    public StandardWallet(String walletID){
        super(walletID);
    }

    @Override
    public double calculateFee(double amount){
        return amount*0.015;
    }

    @Override
    public double getMaxTransactionLimit(){
        return 10000.00;
    }
}
