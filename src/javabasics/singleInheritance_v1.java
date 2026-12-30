package inheritance;

class Dad{
	int money=2000;
	void showMoney() {
		System.out.println("Dad has Rs: "+money);
	}
}
class son extends Dad{
	void usemoney(){
		System.out.println("Son is using the money");
	}
}

public class singleInheritance_v1 {

	public static void main(String[] args) {
		son s=new son();
		s.showMoney();
		s.usemoney();
		

	}

}
