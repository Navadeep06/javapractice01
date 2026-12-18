package arrays;
import java.util.*;
public class userinputarray {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int arr[]=new int[5];
		System.out.println("enter 5 elements: ");
		for(int i=0; i<arr.length;i++) {
			arr[i]=sc.nextInt();
			System.out.println(arr[i]);
		}
		
	}

}
