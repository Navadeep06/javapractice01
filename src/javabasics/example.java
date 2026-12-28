package classandandproject;

class car{
	String color="Blue";
	int speed=0;
	void accelerate() {
		speed=speed+20;
	}
	void brake() {
		speed=0;
	}
	void display() {
		System.out.println("color :"+color);
		System.out.println("speed :"+speed);
	}
	
}

public class example {

	public static void main(String[] args) {
		car c1=new car();
		c1.display();
		

	}

}
