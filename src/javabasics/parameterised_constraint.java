package classandandproject;

class pavish{
	int id;
	String name;
	pavish(int i,String n){
		id=i;
		name=n;
	}
	void display() {
		System.out.println("ID :"+id);
		System.out.println("Name :"+name);
	}
	
}

public class parameterised_constraint {

	public static void main(String[] args) {
		pavish s1=new pavish(101,"Arun");
		pavish s2=new pavish(101,"Anant");
		pavish s3=new pavish(102,"Abi");
		
		s1.display();
		s2.display();
		s3.display();

	}

}
