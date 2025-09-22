package Arrays;
import java.util.*;

public class problem02 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

	    int[] age = new int[3];
	    int[] height = new int[3];
	     String[] name = {"Amar", "Akbar", "Anthony"};

	      	for (int i = 0; i < 3; i++) {
	            System.out.println("enter age of " + name[i]);
	            age[i] = sc.nextInt();
	            System.out.println("enter height of " + name[i]);
	            height[i] = sc.nextInt();
	        }

	        int min_age = age[0], min_index = 0;
	        int max_height = height[0], max_index = 0;

	        for (int i = 1; i < 3; i++) {
	            if (age[i] < min_age) {
	                min_age = age[i];
	                min_index = i;
	            }
	            if (height[i] > max_height) {
	                max_height = height[i];
	                max_index = i;
	            }
	        }

	        System.out.println("youngest = " + name[min_index]);
	        System.out.println("tallest = " + name[max_index]);
	    }
}
