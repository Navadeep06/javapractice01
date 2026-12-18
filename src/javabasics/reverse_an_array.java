package arrays;

import java.util.Scanner;

public class reverse_an_array {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int arr[]=new int[5];
		System.out.println("enter 5 elements: ");
		for(int i=0; i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		for(int j=arr.length-1;j>=0;j--) {
			System.out.print(arr[j]);
		}

	}

}
