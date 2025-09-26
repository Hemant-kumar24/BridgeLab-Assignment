package Methods;
import java .util.*;
public class HandShake {
	public static int calculateHandshakes(int n) {
        return (n * (n - 1)) / 2;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int students = sc.nextInt();

        int result = calculateHandshakes(students);

        System.out.println("Maximum number of handshakes: " + result);
    }
}
