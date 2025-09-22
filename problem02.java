package ControlFlow;
import java.util.Scanner;
public class problem02 {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int year = sc.nextInt();

        if (year >= 1582 && (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0))) {
            System.out.println("leap year");
        } else {
            System.out.println("not leap year");
        }
    }
}
