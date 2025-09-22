package Day02_JavaProgrammingelements;
import java.util.*;
public class problem15 {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter unit price: ");
        double unit = sc.nextDouble();
        System.out.print("enter quantity: ");
        int qty = sc.nextInt();

        double total = unit * qty;
        System.out.println("the total purchase price is inr " + total + " if the quantity " + qty + " and unit price is inr " + unit);
    }
}
