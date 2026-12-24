import java.util.Scanner;

/**
 Q3. Bank Account Management System.

Create a BankAccount class with a private account number, account holder name and balance.
Implement the following methods:
deposit()
withdraw()
checkBalance()
displayAccountDetails()

Ensure that the balance cannot be modified directly from outside the class.
 */
class BankAccount {

    private int accountNumber;
    private String accountHolder;
    private double balance;


    BankAccount(int accountNumber,String accountHolder,double balance){
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = balance;

    }

    public void deposit(double amount){

        if(amount>0){
            balance = balance + amount;
        }
        System.out.println("Deposited ammount is:"+ amount);
        System.out.println("Current balance: "+balance);
        
    }

    public void withdraw(double amount){
         if(amount>0){
            balance = balance - amount;
        }
        System.out.println("Withdrawed ammount is:"+ amount);
        System.out.println("Current balance: "+balance);

    }

    public void checkbalance(){

        System.out.println("Current account balance is "+balance);

    }

    public void displayAccountDetails(){
        System.out.println("Account Holder name:" +accountHolder);
        System.out.println("Account Number: "+ accountNumber);
        System.out.println("Account balance: "+balance);
    }

    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);

        System.out.println("Enter account number:");
        int acNumber = sc.nextInt();

        System.out.println("Enter account holder name:");
        String acHolder = sc.next();

        System.out.println("Enter account balance: ");
        Double  balance = sc.nextDouble();

        System.out.println("Enter amount");
        double amt = sc.nextDouble();

        BankAccount accout = new BankAccount(acNumber, acHolder, balance);

        accout.displayAccountDetails();

        System.out.println("===================================================");
        accout.deposit(amt);

        System.out.println("===================================================");
        accout.withdraw(amt);

        System.out.println("===================================================");
        accout.checkbalance();
        
    }
    
}