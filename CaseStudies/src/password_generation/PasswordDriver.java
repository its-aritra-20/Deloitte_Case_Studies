package password_generation;

public class PasswordDriver {
	public static void main(String[] args) {
		User u=new User("ajay","kumar","18111981","aekpu253m","9438931812");
		u.generateUID();
		u.generatePassword();
	}
}
