package online_shopping_cart;

public class ShoppingDriver {
public static void main(String[] args) {
    Item i1 = new Item("Laptop",55000.0f);
    Item i2 = new Item("Headphone",2500.0f);
    Item i3 = new Item("Mouse",800.0f);
    Cart cart = new Cart();
    cart.addCart(i1, 1);
    cart.addCart(i2, 2);
    cart.addCart(i3, 5);
    cart.calculateTotal();

	}
}
