package arrays;

import java.util.Scanner;

public class second_largest_element_array {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int arr[]=new int[5];
		System.out.println("enter 5 elements: ");
		for(int i=0; i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		int max=arr[0];
		int second=arr[0];
		for(int j=1;j<arr.length;j++) {
			if(arr[j]>max) {
				second=max;
				max=arr[j];
				
			}else if(arr[j]>second && arr[j]!=max){
				second=arr[j];
				
			}
		}
		System.out.println("The max element is : "+max);
		System.out.println("The 2nd max element is : "+second);
	}

}
