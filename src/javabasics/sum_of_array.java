package arrays;

import java.util.Scanner;

public class sum_of_array {

	public static void main(String[] args) {
		int sum=0;
		Scanner sc=new Scanner(System.in);
		int arr[]=new int[5];
		System.out.println("enter 5 elements: ");
		for(int i=0; i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		for(int i=0;i<arr.length;i++) {
			sum=sum+arr[i];
		}
		System.out.println("sum of elements in the array : "+sum);

	}

}
