package javabasics;
import java.util.*;
public class leapyear {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a year");
		int y=sc.nextInt();
		
		if(y%400==0) {
			System.out.println(y+" is a leapyear");
			
		}else if(y%100==0) {
			System.out.println(y+" is not a leapyear");
		}else if(y%4==0) {
			System.out.println(y+" is a leapyear");
		}else {
			System.out.println(y+" is not a leapyear");
		}
		
		

	}

}
