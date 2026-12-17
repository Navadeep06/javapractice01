package digit_extraction_program;

public class armstrong_with_func {

	public static void main(String[] args) {
		int n=153;
		int temp=n;
		int sum=0;
		while(n>0) {
			int digit=n%10;
			sum=sum+(int)Math.powExact(digit, 3);
			n=n/10;
		}
		if(temp==sum) {
			System.out.println("it is an armstrong");
		}else {
			System.out.println("it is an armstrong");
		}

	}

}