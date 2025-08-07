import java.util.Scanner;


public class Main {

    public static void main(String[] args) {

        BankAccount myAccount = new BankAccount("123456789", "Ethan Saguid");
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("Welcome to the Banking App, " + myAccount.getAccountHolderName() + "!");
        System.out.println("Your account number is: " + myAccount.getAccountNumber());


        while (running) {
            System.out.println("\nSelect an option:");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");


            if (scanner.hasNextInt()) {
                int choice = scanner.nextInt();
                double amount;

                switch (choice) {
                    case 1:
                        System.out.print("Enter amount to deposit: $");
                        amount = scanner.nextDouble();
                        myAccount.deposit(amount);
                        break;
                    case 2:
                        System.out.print("Enter amount to withdraw: $");
                        amount = scanner.nextDouble();
                        myAccount.withdraw(amount);
                        break;
                    case 3:
                        System.out.println("Current Balance: $" + myAccount.getBalance());
                        break;
                    case 4:
                        running = false;
                        System.out.println("Thank you for using the banking app. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid option. Please choose a number from 1 to 4.");
                        break;
                }
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
            }
        }
        scanner.close();
    }
}


class BankAccount {

    private String accountNumber;
    private String accountHolderName;
    private double balance;


    public BankAccount(String accountNumber, String accountHolderName) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = 0.0; // Initial balance is always zero
    }


    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }


    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit of $" + amount + " successful. New balance: $" + balance);
        } else {
            System.out.println("Invalid deposit amount. Please enter a positive value.");
        }
    }

    
    public void withdraw(double amount) {
        if (amount > 0) {
            if (balance >= amount) {
                balance -= amount;
                System.out.println("Withdrawal of $" + amount + " successful. New balance: $" + balance);
            } else {
                System.out.println("Insufficient funds. Withdrawal of $" + amount + " failed.");
            }
        } else {
            System.out.println("Invalid withdrawal amount. Please enter a positive value.");
        }
    }
}

