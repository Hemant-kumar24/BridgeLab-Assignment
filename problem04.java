package Arrays;
import java.util.*;

public class problem04 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
	        int num = sc.nextInt();

	        int max_digit = 10;
	        int[] digits = new int[max_digit];
	        int index = 0;

	        while (num != 0) {
	            if (index == max_digit) {
	                max_digit += 10;
	                int[] temp = new int[max_digit];
	                for (int j = 0; j < digits.length; j++) {
	                    temp[j] = digits[j];
	                }
	                digits = temp;
	            }
	            digits[index] = num % 10;
	            num = num / 10;
	            index++;
	        }

	        int first = 0, second = 0;
	        for (int i = 0; i < index; i++) {
	            if (digits[i] > first) {
	                second = first;
	                first = digits[i];
	            } else if (digits[i] > second && digits[i] != first) {
	                second = digits[i];
	            }
	        }

	        System.out.println("largest = " + first);
	        System.out.println("second largest = " + second);
	    }
}
