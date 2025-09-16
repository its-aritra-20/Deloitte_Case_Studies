package BankMagementSystem;

public class Account {
	private int accNo;
	private double balance;
	public Account(int accNo, double balance) {
		
		this.accNo = accNo;
		this.balance = balance;
	}
	public void withdraw(float amount) {
		if(amount<this.balance) {
			this.balance-=amount;
			System.out.println("Current Balance: "+getBalance());
		}
		else {
			System.out.println("Insufficient Balance");
		}
	}
	public void deposit(double amount) {
		this.balance+=amount;
		System.out.println("New Balance: "+getBalance());
	}
	
	public int getAccNo() {
		return accNo;
	}
	public void setAccNo(int accNo) {
		this.accNo = accNo;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	
	
}
