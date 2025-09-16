package password_generation;

public class User {
	private String fname;
	private String lname;
	private String dob;
	private String idp;
	private String phone;
	private String uid;
	private String password;
	public String getUid() {
		return uid;
	}

	public void setUid(String uid) {
		this.uid = uid;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public User(String fname, String lname, String dob, String idp, String phone) {
		super();
		this.fname = fname;
		this.lname = lname;
		this.dob = dob;
		this.idp = idp;
		this.phone = phone;
	}
	
	public void generateUID() {
		uid=fname;
		uid=uid.concat(idp.substring(0,2));
		int sum=0;
		for(int i=0;i<dob.length();i++) {
			sum+=dob.charAt(i)-'0';
		}
		uid=uid.concat(Integer.toString(sum));
		uid+=idp.charAt(idp.length()-1);
		System.out.println("UId generated!!! "+uid  );
	}
	public void generatePassword() {
		password=String.valueOf(fname.charAt(fname.length()-1));
		password+=lname.charAt(0);
		int sum=0;
		for(int i=0;i<dob.length();i++) {
			sum+=dob.charAt(i)-'0';
		}
		password=password.concat(Integer.toString(sum));
		for(int i=0;i<idp.length();i++) {
			if(isVowel(idp.charAt(i))) {
				password+=idp.charAt(i);
			}
		}
		int even=0;
		int odd=0;
		for(int i=0;i<idp.length();i++) {
			if(Character.isDigit(idp.charAt(i))) {
				int n=idp.charAt(i)-'0';
				if(n%2==0) {
					even+=n;
				}else {
					odd+=n;
				}
			}
		}
		password+=even;
		password+=odd;
		System.out.println("Password Generated!! "+password);
	}
	
	
	public boolean isVowel(char ch) {
		ch=Character.toLowerCase(ch);
		return (ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u');
	}
	public String getFname() {
		return fname;
	}
	public void setFname(String fname) {
		this.fname = fname;
	}
	public String getLname() {
		return lname;
	}
	public void setLname(String lname) {
		this.lname = lname;
	}
	public String getDob() {
		return dob;
	}
	public void setDob(String dob) {
		this.dob = dob;
	}
	public String getIdp() {
		return idp;
	}
	public void setIdp(String idp) {
		this.idp = idp;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	
	
}
