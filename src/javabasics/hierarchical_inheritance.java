package inheritance;

class animalp{
	void eat() {
		System.out.println("This animal eats");
	}
}
class doggy extends animalp{
	void bark() {
		System.out.println("dog barks");
	}
	
}
class cat extends animalp{
	void meow() {
		System.out.println("cat can meow");
		
	}
}

public class hierarchical_inheritance {

	public static void main(String[] args) {
		doggy d1=new doggy();
		cat c1=new cat();
		d1.eat();
		d1.bark();
		c1.meow();
		

	}

}
