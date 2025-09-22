package Day02_JavaProgrammingelements;
import java.util.*;
public class problem12 {
	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("enter base: ");
	        double base = sc.nextDouble();
	        System.out.print("enter height: ");
	        double height = sc.nextDouble();

	        double areacm2 = 0.5 * base * height;
	        double areainch2 = areacm2 / (2.54 * 2.54);

	        System.out.println("the area of triangle is " + areacm2 + " cm^2 and " + areainch2 + " inch^2");
	    }
}
