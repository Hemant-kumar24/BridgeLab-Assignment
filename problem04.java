package ControlFlow;
import java.util.*;


public class problem04 {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        boolean is_prime = true;

        if (num <= 1) {
            is_prime = false;
        } else {
            for (int i = 2; i < num; i++) {
                if (num % i == 0) {
                    is_prime = false;
                    break;
                }
            }
        }

        if (is_prime) {
            System.out.println("prime");
        } else {
            System.out.println("not prime");
        }
    }

}
