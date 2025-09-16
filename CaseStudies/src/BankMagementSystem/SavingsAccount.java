package BankMagementSystem;

public class SavingsAccount extends Account{
//	private int interest;
	public SavingsAccount(int accNo,float balance) {
		super(accNo,balance);
		// TODO Auto-generated constructor stub
	}
	public void deposit(double amount) {
		setBalance(getBalance()+0.1*amount+amount);
		System.out.println("New Balance: "+getBalance());
	}
	void show() {
		System.out.println("Account No: "+getAccNo() +" balance:"+getBalance());
	}
}
