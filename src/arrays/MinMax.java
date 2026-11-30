package arrays;

public class MinMax {

	public static void main(String[] args) {
		int[] arr = { 10, 15, 17, 9, 2 };
		int min = arr[0];
		int max = arr[0];

//		for(int i=0;i<=arr.length-1;i++) {
//			if(arr[i]<min) {
//				min=arr[i];
//			}else if(arr[i]>max) {
//				max=arr[i];
//			}
//		}
		
		for (int a : arr) {
			if (a < min) {
				min = a;
			} else if (a > max) {
				max = a;
			}
		}
		
		System.out.println("Minimum:" + min);
		System.out.println("Maximum:" + max);

	}

}
