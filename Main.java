import services.WalletService;
import java.util.*;
import models.Transaction;

class Main{
    public static void main(String[] arg){
        WalletService walletService = new WalletService();

        Scanner sc = new Scanner(System.in);
        System.out.println("======================================================================");
        System.out.println("                   Welcome to the Wallet APP");
        System.out.println("======================================================================");


        while(true){
            System.out.print("\n\n\nChoose a option to perform an action\n\n\n");
            System.out.println("1: Create User & Wallet");
            System.out.println("2: Add Money");
            System.out.println("3: Make Payment");
            System.out.println("4: Transfer Funds");
            System.out.println("5: Check Balance");
            System.out.println("6: View Transaction History");
            System.out.println("7: Exit");

            try {
                int opt = sc.nextInt();
                sc.nextLine();
                switch (opt) {
                    case 1:
                        System.out.print("Enter the User ID: ");
                        String uid = sc.nextLine();

                        System.out.print("Enter your Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter your Phone Number: ");
                        String phoneNum = sc.nextLine();

                        System.out.print("Choose your Wallet Type (Standard / Premium): ");
                        String type = sc.nextLine();

                        walletService.createUserAndWallet(uid, name, phoneNum, type);
                        System.out.println("Wallet created successfully for " + name + "!");
                        break;

                    case 2:
                        System.out.print("Enter your User ID: ");
                        uid = sc.nextLine();

                        System.out.print("Enter the amount to add: ");
                        double amount = sc.nextDouble();
                        sc.nextLine();

                        walletService.addMoney(uid , amount);
                        System.out.println(amount+ " successfully added...");
                        break;

                    case 3:
                        System.out.print("Enter your User ID: ");
                        uid = sc.nextLine();

                        System.out.print("Enter Merchant's Name: ");
                        String merchant = sc.nextLine();

                        System.out.print("Enter payment amount: ");

                        amount = sc.nextDouble();
                        sc.nextLine();

                        walletService.makePayment(uid , merchant , amount);

                        System.out.println(amount+ " successfully sent to " + merchant);
                        break;

                    case 4:
                        System.out.print("Enter the Sender's ID: ");
                        String sender = sc.nextLine();

                        System.out.print("Enter the Receiver's ID: ");
                        String receiver = sc.nextLine();

                        System.out.print("Enter the amount you want to Transfer: ");
                        amount = sc.nextDouble();
                        sc.nextLine();

                        walletService.transferFunds(sender,receiver,amount);

                        System.out.println(amount+ " successfully transferred to "+ receiver);
                        break;

                    case 5:
                        System.out.print("Enter your User ID: ");
                        uid = sc.nextLine();

                        System.out.println(walletService.getBalance(uid));
                        break;

                    case 6:
                        System.out.print("Enter your User ID: ");
                        uid = sc.nextLine();

                        List<Transaction> history = walletService.getTransactionHistory(uid);
                        if (history.isEmpty()) {
                            System.out.println("No transactions found for User ID: " + uid);
                        } else {
                            System.out.println("\n--- Transaction History (" + uid + ") ---");
                            for (Transaction t : history) {
                                System.out.println(t);
                            }
                        }
                        break;

                    case 7:
                        System.out.println("Exiting Wallet App. Goodbye!");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid option. Please choose between 1 and 7.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input format. Please enter numbers where required.");
                sc.nextLine();

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}

