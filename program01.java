package Inheritence;
class Animal{
    String name;
    int age;
    void makesound(){
        System.out.println("animal makes a sound.");
    }
}
class Dog extends Animal{
    @Override
    void makesound(){
        System.out.println("Dog makes sound");
    }
}
class Bird extends Animal{
    @Override
    void makesound(){
        System.out.println("Bird makes sound");
    }
}
class Cat extends Animal{
    @Override
    void makesound(){
        System.out.println("Cat makes sound");
    }
}


public class program01 {
	public static void main(String[] args) {
	    Animal a = new Bird();
	    a.makesound();
	    
	}
}
