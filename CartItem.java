package java_class_andObject;

public class CartItem {
	String itemName;
    double price;
    int quantity;

    public CartItem(String name, double cost, int qty) {
        itemName = name;
        price = cost;
        quantity = qty;
    }

    double calculateTotal() {
        return price * quantity;
    }

    void displayCart() {
        System.out.println("Item: " + itemName);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Cost: " + calculateTotal());
    }

    public static void main(String[] args) {
        CartItem cart = new CartItem("Laptop", 50000, 1);
        cart.displayCart();
    }
}
