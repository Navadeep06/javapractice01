package regular_expressions;
import java.util.*;

public class pangram {

	public static void main(String[] args) {
		//The quick brown fox jumps over a lazy dog.
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a sentence :");
		String s=sc.nextLine();
		s=s.toLowerCase();
		boolean pangram=true;
		for(char ch='a';ch<='z';ch++) {
			if(s.indexOf(ch)==-1) {
				pangram=false;
				break;
			}
		}
		if(pangram) {
			System.out.println("pangram");
		}else {
			System.out.print("Not Pangram");
		}
	}

}
