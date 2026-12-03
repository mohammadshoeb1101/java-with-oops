package ClassesPracticePDF;

import java.util.Scanner;

class BankAccount {
    String accountNumber;
    String accountHolderName;
    String accountType;
    double accountBalance;


    BankAccount(String accountNumber, String accountHolderName, String accountType, double accountBalance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.accountType = accountType;
        this.accountBalance = accountBalance;
    }

    public double deposit(double amount) {


        if (amount > 0) {
            accountBalance += amount;
            System.out.println("Money deposited Successfully.");
        } else {
            System.out.println("Amount should be greater than zero.");
        }
        return accountBalance;

    }

    public double withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdraw amount must be greater than zero.");
        } else if (amount > accountBalance) {
            System.out.println("Insufficient balance.");
        } else if (accountBalance - amount < 500) {
            System.out.println("Minimum balance of Rs. 500 must remain.");
        } else {
            accountBalance -= amount;
            System.out.println("Withdraw Successful.");
        }
        return accountBalance;
    }
    public double checkBalance() {// Getters Setters
        System.out.println("Check Balance: " + this.accountBalance);
        return this.accountBalance;
    }

        public double getAccountBalance() {   // Getter
        return accountBalance;
    }




  public void displayAccountDetails(){
      System.out.println("Account Details: ");
      System.out.println("Account Number : " + accountNumber);
      System.out.println("Account Holder : " + accountHolderName);
      System.out.println("Account Type   : " + accountType);
      System.out.println("Balance        :" + accountBalance);

  }
}
public class Assignment3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Banking Application:");

        System.out.println("Enter Account Number:");
        String accountNumber = sc.nextLine();

        System.out.println("Enter Account Holder Name:");
        String accountHolderName = sc.nextLine();

        System.out.println("Enter Account Type: (Saving / Current)");
        String accountType = sc.nextLine();

        System.out.println("Enter Initial Balance:");
        double initialBalance = sc.nextDouble();

        BankAccount account = new BankAccount(accountNumber, accountHolderName, accountType, initialBalance);
        int choice;
        do {
            System.out.println("\n1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Display Account Details");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    account.deposit(sc.nextDouble());
                    break;
                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    account.withdraw(sc.nextDouble());
                    break;
                case 3:
                    account.checkBalance();
                    break;
                case 4:
                    account.displayAccountDetails();
                    break;
                case 5:
                    System.out.println("Exiting application.");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1 to 5.");
            }
        } while (choice != 5);

        sc.close();



    }
}
