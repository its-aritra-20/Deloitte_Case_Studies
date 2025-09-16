package email_registration;

import java.util.*;

public class EmailRegistrySet {
    
    private Set<String> emailSet = new LinkedHashSet<>();

    
    public boolean registerEmail(String email) {
        if (emailSet.contains(email)) {
            System.out.println("Email already registered: " + email);
            return false;
        }
        emailSet.add(email);
        System.out.println("Email registered: " + email);
        return true;
    }

  
    public boolean isRegistered(String email) {
        return emailSet.contains(email);
    }


    public void listAllEmails() {
        System.out.println("Registered Emails :");
        for (String email : emailSet) {
            System.out.println(email);
        }
    }

    public static void main(String[] args) {
        EmailRegistrySet registry = new EmailRegistrySet();

        registry.registerEmail("aritra@gmail.com");
        registry.registerEmail("ari@gmail.com");
        registry.registerEmail("chakraborty@gmail.com");
        registry.registerEmail("chakraborty@gmail.com"); 

        System.out.println("\nCheck if registered:");
        System.out.println("aritra@gmail.com " + registry.isRegistered("aritra@gmail.com"));
        System.out.println("aritra1234@gmail.com " + registry.isRegistered("aritra1234@gmail.com"));

        registry.listAllEmails();
    }
}
