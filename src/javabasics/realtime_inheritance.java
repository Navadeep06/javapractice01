package inheritance;
class person{
	String name;
	int age;
	person(String name,int age){
		this.name=name;
		this.age=age;
	}
}
class emp extends person{
	int empid;
	double salary;
	emp(String name,int age,int empid,double salary){
		super(name,age);
		this.empid=empid;
		this.salary=salary;
	}
}
class manager extends emp{
	String dept;
	manager(String name,int age,int empid,double salary){
	super(name,age,empid,salary);
	this.dept=dept;
	}
	void display() {
		System.out.println();
	
	
 }
	
}
public class realtime_inheritance {

	public static void main(String[] args) {
		manager m=new manager("navadeep",20,213,100000);
		
		
		
		

	}

}
