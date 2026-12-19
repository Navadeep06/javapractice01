package arrays;
import java.util.*;

public class third_largest {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int a[] = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        int third = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            if (a[i] > first) {
                third = second;
                second = first;
                first = a[i];
            }
            else if (a[i] > second && a[i] != first) {
                third = second;
                second = a[i];
            }
            else if (a[i] > third && a[i] != second && a[i] != first) {
                third = a[i];
            }
        }

        if (third == Integer.MIN_VALUE)
            System.out.println("No third largest element");
        else
            System.out.println("Third largest = " + third);

	}

}
