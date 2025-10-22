import java.util.Scanner;
class ATM {
    private double balance;
    private int pin;
    public ATM(double initialBalance, int pin) {
        this.balance = initialBalance;
        this.pin = pin;
    }

    public boolean checkPin(int enteredPin) {
        return this.pin == enteredPin;
    }
    
    //balance
    public void checkBalance() {
        System.out.println("Your Balance: :" + balance);
    }

    // Deposit money
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Successfully deposited :" + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    // Withdraw money
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Successfully withdrawn :" + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount!");
        }
    }
}

// Main class
class Atmapp{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Create ATM object with initial balance and PIN
        ATM myATM = new ATM(5000.0, 1234);

        System.out.print("Enter your ATM PIN: ");
        int enteredPin = sc.nextInt();

        if (!myATM.checkPin(enteredPin)) {
            System.out.println(" Incorrect PIN! Access Denied.");
            return;
        }

        int choice;
        do {
            System.out.println("\n===== ATM Menu =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    myATM.checkBalance();
                    break;
                case 2:
                    System.out.print("Enter amount to deposit: ");
                    double depositAmount = sc.nextDouble();
                    myATM.deposit(depositAmount);
                    break;
                case 3:
                    System.out.print("Enter amount to withdraw: ");
                    double withdrawAmount = sc.nextDouble();
                    myATM.withdraw(withdrawAmount);
                    break;
                case 4:
                    System.out.println("Thank you for using the ATM!");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 4);
    }
}
