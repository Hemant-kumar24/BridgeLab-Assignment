package ControlFlow;
import java.util.*;

public class problem05 {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int temp = num;
        int sum = 0;

        while (temp != 0) {
            int digit = temp % 10;
            sum += digit * digit * digit;
            temp = temp / 10;
        }

        if (sum == num) {
            System.out.println("armstrong");
        } else {
            System.out.println("not armstrong");
        }
    }
}
