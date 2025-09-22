package Day02_JavaProgrammingelements;
import java.util.*;
public class problem08 {
	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("enter distance in km: ");
	        double km = sc.nextDouble();
	        double miles = km / 1.6;
	        System.out.println("the total miles is " + miles + " mile for the given " + km + " km");
	    }
}
