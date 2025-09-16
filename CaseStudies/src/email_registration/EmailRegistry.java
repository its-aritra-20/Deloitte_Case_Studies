package email_registration;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public class EmailRegistry {
	private Map<String,String> m;

	public EmailRegistry() {
		m = new LinkedHashMap<>();
	}
	public void registerUser(Email u) {
		if(m.containsKey(u.getMail())) {
			System.out.println("Email already exists!!");
			return;
		}
		m.put(u.getMail(), u.getName());
		System.out.println(u.getMail()+" "+u.getName()+" is registered!!");
	}
	public void isRegistered(Email u) {
		if(m.containsKey(u.getMail())) {
			System.out.println("User exist!!");
		}
	}

	public void show() {
		for(Map.Entry<String, String> entry: m.entrySet()) {
			System.out.println(entry.getKey()+" "+entry.getValue());
		}
	}
}
