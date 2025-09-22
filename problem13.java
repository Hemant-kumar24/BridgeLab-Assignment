package Day02_JavaProgrammingelements;
import java.util.*;
public class problem13 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
	    System.out.print("enter perimeter of square: ");
	    double peri = sc.nextDouble();

	    double side = peri / 4;
	    System.out.println("the length of the side is " + side + " whose perimeter is " + peri);
	}
}
