package online_shopping_cart;

public class Product {
	private String pid;
	private String name;
	private int qty;
	public Product(String pid,String name, int qty) {
		super();
		this.pid = pid;
		this.qty = qty;
		this.name=name;
	}
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPid() {
		return pid;
	}
	public void setPid(String pid) {
		this.pid = pid;
	}
	public int getQty() {
		return qty;
	}
	public void setQty(int qty) {
		this.qty = qty;
	}
	public boolean equals(Object obj) {
		if(this==obj) {
			return true;
		}
		if(obj.getClass()==null || getClass()!=obj.getClass()) {
			return false;
		}
		Product p=(Product) obj;
		return pid.equals(p.pid);
	}
	public int hashCode() {
		return pid.hashCode();
	}
	
	
	
}
