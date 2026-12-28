package classandandproject;

class Student{
	int id;
	String name;
}

public class class_identity {

	public static void main(String[] args) {
		Student s1=new Student();
		Student s2=new Student();
		s1.id=101;
		s2.name="Anbu unlimited";
		s2.id=101;
		s2.name="rajan";
		System.out.println(s1==s2);
		

	}

}
