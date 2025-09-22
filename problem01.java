package ControlFlow;
import java.util.Scanner;
public class problem01 {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int year = sc.nextInt();

        if (year < 1582) {
            System.out.println("year not valid");
        } else {
            if (year % 400 == 0) {
                System.out.println("leap year");
            } else if (year % 100 == 0) {
                System.out.println("not leap year");
            } else if (year % 4 == 0) {
                System.out.println("leap year");
            } else {
                System.out.println("not leap year");
            }
        }
    }
}
