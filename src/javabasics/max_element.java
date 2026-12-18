package arrays;

import java.util.*;

public class max_element {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int arr[]=new int[5];
		System.out.println("enter 5 elements: ");
		for(int i=0; i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		int max=arr[0];
		for(int j=0;j<arr.length;j++) {
			if(arr[j]>max) {
				max=arr[j];
				
			}			
		}
		System.out.println("The max element is : "+max);
	}

}
