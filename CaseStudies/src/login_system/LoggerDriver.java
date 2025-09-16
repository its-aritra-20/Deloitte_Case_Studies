package login_system;

public class LoggerDriver {
	public static void main(String[] args) {
        Logger logger = new Logger();

        User u1 = new User("aritra", "pass123");
        User u2 = new User("hello", "secure456");
        User u3 = new User("aritra", "sameusernamewrongpass");

        logger.addUser(u1);
        logger.addUser(u2);
        
        logger.logUser(u1); 
        logger.logUser(u3); 
        logger.logUser(new User("unknown","nopass")); 
	}
}
