package online_shopping_cart;

public class Shop {
	public static void main(String[] args) {
		Cart pc=new Cart("100");
		Product processor=new Product("3","Intel Ultra 5 125H",45000);
		Product ram=new Product("2","LPDDR5X 7457mhz 16gb",10000);
		Product storage=new Product("1","WD SN570 1Tb",6500);
		pc.addToCart(processor);
		pc.addToCart(processor);
		pc.addToCart(ram);
		pc.addToCart(storage);
		pc.display();
		pc.displayInSortedPid();
	}
}
