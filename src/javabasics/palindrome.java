package digit_extraction_program;

public class palindrome {

	public static void main(String[] args) {
		int n=122;
		int temp=n;
		int rev=0;
		while(n>0) {
			int digit=n%10;
			rev=rev*10+digit;
			n=n/10;
		}
		if(rev==temp) {
			System.out.println("the number is palindrome");
		}else {
			System.out.println("the number is not palindrome");
		}

	}

}
