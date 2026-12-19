package arrays;
import java.util.*;

public class product_of_all_elements {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int a[] = new int[n];

        int product = 1;

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            product = product * a[i];
        }

        System.out.println("Product = " + product);

	}

}
