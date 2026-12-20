package arrays;

import java.util.Scanner;

public class matrix_multiplication {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int res[][]=new int[2][2];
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
				res[i][j]=0;
				for(int k=0;k<2;k++) {
					res[i][j]=arr[i][k]*ar[k][j];
				}
			}	
		}
		System.out.println("product of Matrix A & B is :");
		for(int i=0; i<2;i++) {
			for (int j=0;j<2;j++) {
				
				System.out.print(res[i][j]+" ");
			}
			System.out.println();
		}

	}

}
