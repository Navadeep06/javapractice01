package javabasics;
import java.util.*;

public class ternaryop {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a,b,c,d;
		a=sc.nextInt();
		b=sc.nextInt();
		c=sc.nextInt();
		d=sc.nextInt();
		
		int max=(a>b)?a:b;
		max=(max>c)?max:c;
	    max=(max>d)?max:d;
	    
	    System.out.println("maximum: "+max);

	}

}
