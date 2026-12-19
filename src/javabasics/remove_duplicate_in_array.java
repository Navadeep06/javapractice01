package arrays;
import java.util.*;

public class remove_duplicate_in_array {

	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int a[] = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.println("After removing duplicates:");

        for (int i = 0; i < n; i++) {
            int count = 0;

            for (int j = 0; j < i; j++) {
                if (a[i] == a[j]) {
                    count++;
                    break;
                }
            }

            if (count == 0) {
                System.out.print(a[i] + " ");
            }
        }

	}

}
