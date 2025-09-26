package java_class_andObject;

public class mobilePhone {
	 String brand;
	    String model;
	    double price;

	    void displayPhoneDetails() {
	        System.out.println("Brand: " + brand);
	        System.out.println("Model: " + model);
	        System.out.println("Price: " + price);
	    }

	    public static void main(String[] args) {
	        mobilePhone phone = new mobilePhone();
	        phone.brand = "Samsung";
	        phone.model = "Galaxy S24";
	        phone.price = 75000;

	        phone.displayPhoneDetails();
	    }
}
