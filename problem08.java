package Arrays;
import java.util.*;
public class problem08 {
	public static void main(String[] args) {
	 Scanner sc = new Scanner(System.in);
     int n = sc.nextInt();

     int[] phy = new int[n];
     int[] chem = new int[n];
     int[] math = new int[n];
     double[] percent = new double[n];
     String[] grade = new String[n];

     for (int i = 0; i < n; i++) {
         phy[i] = sc.nextInt();
         chem[i] = sc.nextInt();
         math[i] = sc.nextInt();

         double avg = (phy[i] + chem[i] + math[i]) / 3.0;
         percent[i] = avg;

         if (avg >= 90) grade[i] = "A";
         else if (avg >= 75) grade[i] = "B";
         else if (avg >= 50) grade[i] = "C";
         else grade[i] = "D";
     }

     for (int i = 0; i < n; i++) {
         System.out.println(phy[i] + " " + chem[i] + " " + math[i] + " " + percent[i] + " " + grade[i]);
     }
 }
}
