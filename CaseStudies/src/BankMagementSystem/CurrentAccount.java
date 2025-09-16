package BankMagementSystem;

public class CurrentAccount extends Account{
	public CurrentAccount(int accNo,double balance) {
		super(accNo,balance);
		// TODO Auto-generated constructor stub
	}
	void show() {
		System.out.println("Account No: "+getAccNo() +" balance:"+getBalance());
	}
}
