package Day02_JavaProgrammingelements;
import java.util.*;
public class problem16 {
	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("enter number of students: ");
	        int n = sc.nextInt();

	        int shakes = (n * (n - 1)) / 2;
	        System.out.println("the maximum number of possible handshakes is " + shakes);
	    }
}
