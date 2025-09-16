package login_system;

import java.util.Date;
import java.util.Hashtable;
import java.util.Random;

public class Logger {
	private Hashtable<String,String> h;
	Logger(){
		h=new Hashtable<String,String>();
		
	}
	public void addUser(User u) {
		h.put(u.getName(), u.getPassword());
		System.out.println(u.getName()+" has been registered");
	}
	public void logUser(User u) {
		if(h.containsKey(u.getName())) {
			String password=h.get(u.getName());
			Random r=new Random();
			if(password.equals(u.getPassword())) {
				Date d=new Date();
				System.out.println("Hi "+u.getName() + ", welcome to the portal.");
				System.out.println("Please stay connected...");
				System.out.println("Logged in "+d.getTime());
				System.out.println("Your subscription id :"+r.nextInt(10000));
			}
			else {
				System.out.println("Incorrect password for "+u.getName());
			}
		}
		else {
			System.out.println("User does'nt exists");
		}
	}
}
