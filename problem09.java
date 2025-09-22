package Arrays;
import java.util.*;

public class problem09 {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[][] marks = new int[n][3];
        double[] percent = new double[n];
        String[] grade = new String[n];

        for (int i = 0; i < n; i++) {
            marks[i][0] = sc.nextInt();
            marks[i][1] = sc.nextInt();
            marks[i][2] = sc.nextInt();

            double avg = (marks[i][0] + marks[i][1] + marks[i][2]) / 3.0;
            percent[i] = avg;

            if (avg >= 90) grade[i] = "A";
            else if (avg >= 75) grade[i] = "B";
            else if (avg >= 50) grade[i] = "C";
            else grade[i] = "D";
        }

        for (int i = 0; i < n; i++) {
            System.out.println(marks[i][0] + " " + marks[i][1] + " " + marks[i][2] + " " + percent[i] + " " + grade[i]);
        }
    }


}
