package email_registration;

public class Email {
	private String mail;
	private String name;
	public Email(String mail, String name) {
		super();
		this.mail = mail;
		this.name = name;
	}
	public String getMail() {
		return mail;
	}
	public void setMail(String mail) {
		this.mail = mail;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
}
