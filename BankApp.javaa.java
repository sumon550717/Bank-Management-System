import java.util.*;

class Account {
    private String accNumber;
    private String name;
    private double balance;

    public Account(String accNumber, String name, double balance) {
        this.accNumber = accNumber;
        this.name = name;
        this.balance = balance;
    }

    public String getAccNumber() { return accNumber; }
    public String getName() { return name; }
    public double getBalance() { return balance; }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) throws Exception {
        if (amount > balance) {
            throw new Exception("Insufficient Balance!");
        }
        balance -= amount;
    }
}

public class BankApp {
    static HashMap<String, Account> accounts = new HashMap<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Bank Management System ---");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");
            
            int choice = sc.nextInt();
            switch (choice) {
                case 1 -> createAccount();
                case 2 -> depositMoney();
                case 3 -> withdrawMoney();
                case 4 -> checkBalance();
                case 5 -> System.exit(0);
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    static void createAccount() {
        System.out.print("Enter Account Number: ");
        String accNum = sc.next();
        System.out.print("Enter Name: ");
        String name = sc.next();
        System.out.print("Enter Initial Balance: ");
        double bal = sc.nextDouble();

        accounts.put(accNum, new Account(accNum, name, bal));
        System.out.println("Account Created Successfully!");
    }

    static void depositMoney() {
        System.out.print("Enter Account Number: ");
        String accNum = sc.next();
        if (accounts.containsKey(accNum)) {
            System.out.print("Enter Amount: ");
            double amt = sc.nextDouble();
            accounts.get(accNum).deposit(amt);
            System.out.println("Deposit Successful!");
        } else {
            System.out.println("Account not found!");
        }
    }

    static void withdrawMoney() {
        System.out.print("Enter Account Number: ");
        String accNum = sc.next();
        if (accounts.containsKey(accNum)) {
            System.out.print("Enter Amount: ");
            double amt = sc.nextDouble();
            try {
                accounts.get(accNum).withdraw(amt);
                System.out.println("Withdraw Successful!");
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        } else {
            System.out.println("Account not found!");
        }
    }

    static void checkBalance() {
        System.out.print("Enter Account Number: ");
        String accNum = sc.next();
        if (accounts.containsKey(accNum)) {
            System.out.println("Balance: " + accounts.get(accNum).getBalance());
        } else {
            System.out.println("Account not found!");
        }
    }
}
