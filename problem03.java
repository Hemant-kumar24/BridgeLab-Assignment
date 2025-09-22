package ControlFlow;
import java.util.*;
public class problem03 {
	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        int phy = sc.nextInt();
	        int chem = sc.nextInt();
	        int math = sc.nextInt();

	        int total = phy + chem + math;
	        double avg = total / 3.0;

	        System.out.println("average = " + avg);

	        if (avg >= 90) {
	            System.out.println("grade A");
	        } else if (avg >= 75) {
	            System.out.println("grade B");
	        } else if (avg >= 50) {
	            System.out.println("grade C");
	        } else {
	            System.out.println("grade D");
	        }
	    }
}
