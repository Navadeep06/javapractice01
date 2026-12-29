package classandobject;
class stu{
	private int age;
	public void setAge(int age) {
		this.age=age;
	}
	public int getAge() {
		return age;
	}
}

public class Getter_and_Setter {

	public static void main(String[] args) {
		stu s=new stu();
		s.setAge(24);
		System.out.println(s.getAge());

	}

}
