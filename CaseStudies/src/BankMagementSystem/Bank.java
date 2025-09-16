package BankMagementSystem;

public class Bank {
	public static void main(String[] args) {
		SavingsAccount s1=new SavingsAccount(1000, 500);
		s1.deposit(100);
		s1.show();
		CurrentAccount c1=new CurrentAccount(1000, 500);
		c1.deposit(100);
		c1.show();
		
	}
}
