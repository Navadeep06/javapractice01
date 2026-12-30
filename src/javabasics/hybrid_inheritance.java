package inheritance;
class animalq{
	void eat() {
		System.out.println("animal eats");
	}
}
class dogs extends animalq{
	void bark() {
		System.out.println("dog barks");
	}
}
class cats extends animalq{
	void meow() {
		System.out.println("cat meows");
	}
}
class puppy extends dogs{
	void weep() {
		System.out.println("puppy weeps");
	}
	
}
public class hybrid_inheritance {

	public static void main(String[] args) {
		puppy p1=new puppy();

	}

}
