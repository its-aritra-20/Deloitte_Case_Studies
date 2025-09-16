package online_shopping_cart;

import java.util.ArrayList;
import java.util.List;

public class Cart {
	private List<Item> cart;
	private List<Integer> qty;
	Cart(){
		cart=new ArrayList<Item>();
		qty=new ArrayList<>();
	}
	public void addCart(Item item,int quantity) {
		cart.add(item);
		qty.add(quantity);
	}
	public void calculateTotal() {
		int total=0;
		for(int i=0;i<cart.size();i++) {
			total+=cart.get(i).getPrice()*qty.get(i).intValue();
		}
		System.out.println("Total Cart Value is :"+total);
	}
}
