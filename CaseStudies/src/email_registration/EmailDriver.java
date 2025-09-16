package email_registration;

public class EmailDriver {
	public static void main(String[] args) {
		Email e1=new Email("aritra@gmail.com", "aritra");
		Email e2=new Email("chakraborty@gmail.com", "chakraborty");
		Email e3=new Email("aritra@gmail.com", "chakraborty");
		EmailRegistry r=new EmailRegistry();
		r.registerUser(e1);
		r.registerUser(e2);
		r.registerUser(e3);
		r.isRegistered(e2);
		r.show();
		
	}
}
