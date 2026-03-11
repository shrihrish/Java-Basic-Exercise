import java.io.*;
 class Animal {
	public void speak() {
	System.out.println("I am speak of base class animal");
}
 }
	 class Dog extends Animal {
		public void speak() {
			System.out.println(" I am speak method of derived class Dog barks");
		}
	
	 
	 void speakAsAnimal() {
	        super.speak();
	    }
	 }

public class MethodOverridingExample {

	public static void main(String[] args) {
		
		Animal a = new Animal();
		Dog d1 =  new Dog();
		d1.speak();
		a.speak();
		
		Animal animal =  new Dog();
		animal.speak();
		
	}
		

	}


