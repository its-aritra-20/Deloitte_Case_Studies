package online_shopping_cart;

public class Item {
	private String name;
	private float price;
//	private String quantity;
	
	public Item(String name, float price) {
		this.name = name;
		this.price = price;
//		this.quantity = quantity;
	}
//	public float calculateTotal()
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public float getPrice() {
		return price;
	}
	public void setPrice(float price) {
		this.price = price;
	}
//	public String getQuantity() {
//		return quantity;
//	}
//	public void setQuantity(String quantity) {
//		this.quantity = quantity;
//	}
	
}
