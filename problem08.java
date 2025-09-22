package ControlFlow;

import java.util.*;

public class problem08 {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int temp = num;
        int sum = 0;

        while (temp != 0) {
            sum += temp % 10;
            temp = temp / 10;
        }

        if (num % sum == 0) {
            System.out.println("harshad");
        } else {
            System.out.println("not harshad");
        }
    }
}
