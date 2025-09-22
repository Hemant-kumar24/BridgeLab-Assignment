package Arrays;
import java.util.*;
public class problem01 {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] salary = new double[10];
        double[] service = new double[10];
        double[] bonus = new double[10];
        double[] new_salary = new double[10];

        double total_old = 0;
        double total_bonus = 0;
        double total_new = 0;

        for (int i = 0; i < 10; i++) {
            System.out.println("enter salary of employee " + (i+1));
            double s = sc.nextDouble();
            System.out.println("enter years of service of employee " + (i+1));
            double y = sc.nextDouble();

            if (s <= 0 || y < 0) {
                System.out.println("invalid input, enter again");
                i--;
                continue;
            }
            salary[i] = s;
            service[i] = y;
        }

        for (int i = 0; i < 10; i++) {
            if (service[i] > 5) {
                bonus[i] = salary[i] * 0.05;
            } else {
                bonus[i] = salary[i] * 0.02;
            }
            new_salary[i] = salary[i] + bonus[i];

            total_old += salary[i];
            total_bonus += bonus[i];
            total_new += new_salary[i];
        }

        System.out.println("total old salary = " + total_old);
        System.out.println("total bonus = " + total_bonus);
        System.out.println("total new salary = " + total_new);
    }
}
