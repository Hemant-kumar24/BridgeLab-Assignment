package java_class_andObject;

public class Student {
	String name;
    int rollNumber;
    int marks;

    // Constructor
    Student(String n, int r, int m) {
        name = n;
        rollNumber = r;
        marks = m;
    }

    String calculateGrade() {
        if (marks >= 90) return "A";
        else if (marks >= 75) return "B";
        else if (marks >= 50) return "C";
        else return "D";
    }

    void displayDetails() {
        System.out.println("Student Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + calculateGrade());
    }

    public static void main(String[] args) {
        Student s = new Student("Hemant", 31, 92);
        s.displayDetails();
    }
}
