package arrays;
import java.util.*;

public class left_rotation_array {

	public static void main(String[] args) {
		int arr[]= {1,2,3,4,5};
		int n=arr.length;
		int k=2;
		for(int r=1;r<=k;r++) {
			int first=arr[0];
			for(int i=0;i<n-1;i++) {
				arr[i]=arr[i+1];
				
			}
			arr[n-1]=first;
		}
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]+" ");
		}
		
		

	}

}
