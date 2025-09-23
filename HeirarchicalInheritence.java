package Inheritence;
class Person{
    String name;
    int age;
    Person(String name,int age){
        this.name=name;
        this.age=age;
    }
    public void displayInfo() {
    	System.out.println("name-> "+name+ " Age -> "+age);
    }
}
class Teacher extends Person{
    String subject;
    Teacher(String name,int age,String subject){
        super(name,age);
        this.subject=subject;
    }
    void displayRole(){
    	super.displayInfo();
        System.out.println("teacher have subjects");
    }
}
class Student extends Person{
    String grade;
    Student(String name,int age,String grade){
        super(name, age);
        this.grade=grade;
    }
    void displayRole(){
    	super.displayInfo();
        System.out.println("students have grades");
    }
}
public class HeirarchicalInheritence {
	public static void main(String[] args) {
        Student s = new Student("hemant", 21,"a+");
        s.displayRole();
    }
}
