package inheritance;
class animal{
	//variables
	//methods
	void eat() {
		System.out.println("Animal is eating");
	}
}
class dog extends animal{
	
	//additional variables
	//additional methods
	void bark() {
		System.out.println("Dog is barking");
	}
}

public class v1_Inheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		dog d=new dog();
		d.bark();
		d.eat();

	}

}
