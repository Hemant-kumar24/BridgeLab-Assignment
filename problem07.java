package ControlFlow;
import java.util.*;
public class problem07 {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double weight = sc.nextDouble();
        double height_cm = sc.nextDouble();

        double height_m = height_cm / 100;
        double bmi = weight / (height_m * height_m);

        System.out.println("bmi = " + bmi);

        if (bmi < 18.5) {
            System.out.println("underweight");
        } else if (bmi < 24.9) {
            System.out.println("normal");
        } else if (bmi < 29.9) {
            System.out.println("overweight");
        } else {
            System.out.println("obese");
        }
    }
}
