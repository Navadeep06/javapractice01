package arrays;

import java.util.*;

public class matrix_addition {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int sum[][]=new int[2][2];
		System.out.print("matrix 1:");
		int arr[][]=new int[2][2];
		for(int i=0;i<2;i++) {
			for(int j=0;j<2;j++) {
				arr[i][j]=sc.nextInt();
			}
		}
		System.out.print("matrix 2:");
		int ar[][]=new int[2][2];
		for(int i=0;i<2;i++) {
			for(int j=0;j<2;j++) {
				ar[i][j]=sc.nextInt();
			}
		}
		for(int i=0; i<2;i++) {
			for (int j=0;j<2;j++) {
				sum[i][j]=arr[i][j]+ar[i][j];
				}
		}
		System.out.println("Sum of Matrix A & B is :");
		for(int i=0; i<2;i++) {
			for (int j=0;j<2;j++) {
				
				System.out.print(sum[i][j]+" ");
			}
			System.out.println();
		}


	}

}
