package arrays;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayRotation90Deg {
	
	static void reverseArrayLtoR(int[][] a, int r) {

		int start = 0;
		int end = a.length - 1;

		reverseArray(a, start, end);
		reverseArray(a, start, r);
		reverseArray(a, r + 1, end);

	}

	static void reverseArray(int[][] a, int start, int end) {

		int[] temp;

		while (start < end) {
			temp = a[end];
			a[end] = a[start];
			a[start] = temp;
			start++;
			end--;
		}

	}

	public static void main(String[] args) {

		int[][] arr = new int[3][3];
		arr[0][0] = 1;
		arr[0][1] = 2;
		arr[0][2] = 3;

		arr[1][0] = 4;
		arr[1][1] = 5;
		arr[1][2] = 6;

		arr[2][0] = 7;
		arr[2][1] = 8;
		arr[2][2] = 9;
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter how many times you want to roate the array:");
		int r = sc.nextInt();

		int[][] b = new int[3][3];

		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				b[j][i] = arr[i][j];
			}
//			System.out.print(a[i][j]+" ");
		}
		System.out.println(Arrays.deepToString(b));
		
		reverseArrayLtoR(arr, r);
		System.out.println("After Array Rotation:");
		System.out.println(Arrays.toString(arr));

	
	}
}
