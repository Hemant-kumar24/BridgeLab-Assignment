package Arrays;
import java.util.*;

public class problem03 {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        int max_digit = 10;
        int[] digits = new int[max_digit];
        int index = 0;

        while (num != 0 && index < max_digit) {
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
