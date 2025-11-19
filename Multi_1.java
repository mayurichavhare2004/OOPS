package OOPS;
//multilevel
class Bank {
	 String bankName = "State Bank of India";
	 double balance = 5000;

	 void displayBankDetails() {
	     System.out.println("Bank Name: " + bankName);
	     System.out.println("Current Balance: " + balance);
	 }
	}

	class ATM extends Bank {

	 void withdraw(double amount) {
	     if (amount <= balance) {
	         balance -= amount;
	         System.out.println("₹" + amount + " withdrawn successfully.");
	         System.out.println("Remaining Balance: " + balance);
	     } else {
	         System.out.println("Insufficient balance");
	     }
	 }

	 void deposit(double amount) {
	     balance += amount;
	     System.out.println("" + amount + " deposited successfully.");
	     System.out.println("Updated Balance: " + balance);
	 }
	}

	class OnlineTransaction extends ATM {

	 void transfer(double amount, String receiver) {
	     if (amount <= balance) {
	         balance -= amount;
	         System.out.println("" + amount + " transferred successfully to " + receiver + ".");
	         System.out.println("Remaining Balance: ₹" + balance);
	     } else {
	         System.out.println("Transfer failed: Insufficient balance");
	     }
	 }

	}
	

public class Multi_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		OnlineTransaction A1 = new OnlineTransaction();
		A1.displayBankDetails();
		A1.withdraw(50000);
		A1.transfer(20000, "abc");
		A1.deposit(10000);

	}

}




