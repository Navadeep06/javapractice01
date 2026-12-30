package inheritance;
class animalk{
	void eat() {
		System.out.println("Animal eats");
	}
}
class Dog extends animalk{
	void bark() {
		System.out.println("dog barks");
	}
}
class pup extends Dog{
	void weep() {
		System.out.println("puppy weeps");
	}
}
public class multilevel_inheritance {

	public static void main(String[] args) {
		pup p= new pup();
		p.eat();
		p.bark();
		p.weep();
		

	}

}
