package arrays;

import java.util.Arrays;

public class MoveZeroesRight {

	public static void main(String[] args) {
		int[] arr = { 3, 0, 0, 4, 0, 6, 0, 7, 0, 0 };
		int index = 0;

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] != 0) {
				int temp = arr[i];
				arr[i] = arr[index];
				arr[index] = temp;
				index++;
			}
//			System.out.println(Arrays.toString(arr[i]));	
		}
		
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}

	}

}
