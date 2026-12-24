

/**
 Q6. Custom Exception for ATM Transactions.

Create an ATM application with the following operations:
Check balance.
Deposit money.
Withdraw money.
Create custom exceptions for:
Insufficient balance.
Invalid withdrawal amount.
Invalid deposit amount.
Handle all exceptions appropriately.
 */
import java.util.Scanner;

class InsufficientBalanceException extends Exception {

    InsufficientBalanceException(String msg) {
        super(msg);
    }
}

class InvalidWithdrawException extends Exception {

    InvalidWithdrawException(String msg) {
        super(msg);
    }
}

class InvalidDepositException extends Exception {

    InvalidDepositException(String msg) {
        super(msg);
    }
}

class ATM {

    double balance = 5000;

    void checkBalance() {

        System.out.println("Balance: " + balance);
    }

    void deposit(double amount) throws InvalidDepositException {

        if (amount <= 0) {
            throw new InvalidDepositException("Invalid deposit amount.");
        }

        balance = balance + amount;
        System.out.println("Deposit successful.");
    }

    void withdraw(double amount)
            throws InvalidWithdrawException, InsufficientBalanceException {

        if (amount <= 0) {
            throw new InvalidWithdrawException("Invalid withdrawal amount.");
        }

        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient balance.");
        }

        balance = balance - amount;
        System.out.println("Withdrawal successful.");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ATM atm = new ATM();

        System.out.println("1. Check Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");

        System.out.println("Enter your choice:");
        int choice = sc.nextInt();

        try {

            switch (choice) {

                case 1:
                    atm.checkBalance();
                    break;

                case 2:
                    System.out.println("Enter deposit amount:");
                    double deposit = sc.nextDouble();

                    atm.deposit(deposit);
                    break;

                case 3:
                    System.out.println("Enter withdrawal amount:");
                    double withdraw = sc.nextDouble();

                    atm.withdraw(withdraw);
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } catch (InvalidDepositException |
                 InvalidWithdrawException |
                 InsufficientBalanceException e) {

            System.out.println(e.getMessage());
        }
    }
}