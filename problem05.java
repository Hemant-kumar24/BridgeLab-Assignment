package Day02_JavaProgrammingelements;

public class problem05 {
	 public static void main(String[] args) {
	        int pens = 14, students = 3;
	        int perstudent = pens / students;
	        int remaining = pens % students;
	        System.out.println("the pen per student is " + perstudent + " and the remaining pen not distributed is " + remaining);
	    }
}
