package online_shopping_cart;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Cart {
	private String cid;
	private Map<String,Product> cart;
	public Cart(String cid) {
		super();
		this.cid = cid;
		cart=new LinkedHashMap<String, Product>();
	}
	public void addToCart(Product p) {
		if(cart.containsKey(p.getPid())) {
			System.out.println("Item already added in the cart");
			return;
		}
		cart.put(p.getPid(),p);
		System.out.println(p.getName()+" is added to cart "+getCid());
	}
	public void display() {
		for(Product p:cart.values()) {
			System.out.println(p.getPid()+" "+p.getName()+" "+p.getQty());
		}
	}
	public void displayInSortedPid() {
		List<Product> sorted=new ArrayList<>(cart.values());
		sorted.sort(Comparator.comparing(Product::getPid));
		for(Product p:sorted) {
			System.out.println(p.getPid()+" "+p.getName()+" "+p.getQty());
		}
	}
	
	public String getCid() {
		return cid;
	}
	public void setCid(String cid) {
		this.cid = cid;
	}
	
	
}
