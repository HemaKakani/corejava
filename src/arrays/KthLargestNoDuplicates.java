package arrays;

import java.util.Scanner;

public class KthLargestNoDuplicates {

	static int[] a = {4, 3, 5, 7, 3, 5, 9, 2};
	
	static void largest(int k) {
		
		int max=Integer.MAX_VALUE;
		for(int i=1;i<=k;i++) {
			int currentMax=Integer.MIN_VALUE;
			
			for(int j=0;j<a.length;j++) {
				if(a[j]<max && currentMax<a[j]) {
					currentMax=a[j];
				}
			}
			max=currentMax;
			
		}
		System.out.println("Kth Largest element with duplicates: " + max);
		
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the K value where you want to check the largest element:");
		int k = sc.nextInt();

		largest(k);
	}

}
