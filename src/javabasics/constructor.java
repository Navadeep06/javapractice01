package classandandproject;
class Students{
	int id;
	String name;
	Students(){
		id=101;
		name="Abi";
	}
	void display() {
		System.out.println(id);
		System.out.println(name);
	}
}
public class constructor {

	public static void main(String[] args) {
		Students s1=new Students();
		s1.display();
		

	}

}
