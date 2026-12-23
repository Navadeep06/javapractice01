package regular_expressions;

import java.util.Scanner;

public class valid_password {

	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Password : ");
        String pw = sc.nextLine();
//?=.* positive lookup
        if (pw.matches("(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[!@#$%^&*+=]){8,}")) {

            System.out.println("Valid password");

        } else {

            System.out.println("Invalid password");
        }

        sc.close();

	}

}
