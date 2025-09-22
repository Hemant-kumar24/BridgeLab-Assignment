package Arrays;
import java .util.*;

public class problem05 {
	  public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        int num = sc.nextInt();

	        int count = 0;
	        int temp = num;
	        while (temp != 0) {
	            temp = temp / 10;
	            count++;
	        }

	        int[] arr = new int[count];
	        temp = num;
	        for (int i = 0; i < count; i++) {
	            arr[i] = temp % 10;
	            temp = temp / 10;
	        }

	        System.out.print("reverse = ");
	        for (int i = 0; i < count; i++) {
	            System.out.print(arr[i]);
	        }
	    }
}
