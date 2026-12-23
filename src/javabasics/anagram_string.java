package regular_expressions;

import java.util.Arrays;
import java.util.*;
public class anagram_string {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter String A : ");
		
		String s1=sc.nextLine();
		System.out.println("Enter String B : ");
		String s2=sc.nextLine();
		char a[]=s1.toCharArray();
		char b[]=s2.toCharArray();
		Arrays.sort(a);//eilnst
		Arrays.sort(b);//eilnst
		if(Arrays.equals(a, b)) {
			System.out.println("It is Anagram");
		}else {
			System.out.println("Not aAnagram");
		}

	}

}
