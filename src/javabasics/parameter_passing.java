package methods;

public class parameter_passing {
	static void inc(int x) {
		x++;
		x++;
		System.out.println(x);
		
	}

	public static void main(String[] args) {
		int a=10,b=15;
		inc(a);
		System.out.println(a);
		

	}

}
