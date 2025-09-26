package java_class_andObject;

public class item {
	 int itemCode;
	    String itemName;
	    double price;

	    void displayItemDetails() {
	        System.out.println("Item Code: " + itemCode);
	        System.out.println("Item Name: " + itemName);
	        System.out.println("Price per unit: " + price);
	    }

	    double calculateTotalCost(int quantity) {
	        return price * quantity;
	    }

	    public static void main(String[] args) {
	        item i = new item();
	        i.itemCode = 1001;
	        i.itemName = "Pen";
	        i.price = 10;

	        i.displayItemDetails();
	        int quantity = 5;
	        System.out.println("Total cost for " + quantity + " items: " + i.calculateTotalCost(quantity));
	    }
}
