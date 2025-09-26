package java_class_andObject;

public class Bank {
	 String accountHolder;
	    int accountNumber;
	    double balance;

	    Bank(String holder, int number, double initialBalance) {
	        accountHolder = holder;
	        accountNumber = number;
	        balance = initialBalance;
	    }

	    void deposit(double amount) {
	        balance += amount;
	        System.out.println("Deposited: " + amount);
	    }

	    void withdraw(double amount) {
	        if (amount <= balance) {
	            balance -= amount;
	            System.out.println("Withdrawn: " + amount);
	        } else {
	            System.out.println("Insufficient balance!");
	        }
	    }

	    void displayBalance() {
	        System.out.println("Account Holder: " + accountHolder);
	        System.out.println("Account Number: " + accountNumber);
	        System.out.println("Current Balance: " + balance);
	    }

	    public static void main(String[] args) {
	        Bank account = new Bank("Hemant", 12345, 2000);
	        account.deposit(500);
	        account.withdraw(300);
	        account.displayBalance();
	    }
}
