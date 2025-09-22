package Arrays;
import java.util.*;

public class problem06 {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        double[] weight = new double[n];
        double[] height = new double[n];
        double[] bmi = new double[n];
        String[] status = new String[n];

        for (int i = 0; i < n; i++) {
            weight[i] = sc.nextDouble();
            height[i] = sc.nextDouble();
            double h_m = height[i] / 100;
            bmi[i] = weight[i] / (h_m * h_m);

            if (bmi[i] < 18.5) status[i] = "underweight";
            else if (bmi[i] < 24.9) status[i] = "normal";
            else if (bmi[i] < 29.9) status[i] = "overweight";
            else status[i] = "obese";
        }

        for (int i = 0; i < n; i++) {
            System.out.println(weight[i] + " " + height[i] + " " + bmi[i] + " " + status[i]);
        }
    }
}
