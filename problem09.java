package Day02_JavaProgrammingelements;
import java.util.*;
public class problem09 {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter your height in cm: ");
        double cm = sc.nextDouble();

        double inches = cm / 2.54;
        int feet = (int) (inches / 12);
        double remInches = inches % 12;

        System.out.println("your height in cm is " + cm + " while in feet is " + feet + " and inches is " + remInches);
    }
}
