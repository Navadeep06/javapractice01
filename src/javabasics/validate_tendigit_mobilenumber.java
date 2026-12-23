package regular_expressions;

import java.util.Scanner;

public class validate_tendigit_mobilenumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter mobile number: ");
		String mobile=sc.nextLine();
		if(mobile.matches("[0-9]{10}")) {
			System.out.println("valid mobile number");
		}else {
			System.out.println("Invalid");
		}

	}

}
