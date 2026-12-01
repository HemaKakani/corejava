package arrays;

import java.util.Arrays;

public class ReverseArrayObjects {

	static void reverseArray(Object[] a, int start, int end) {

		Object temp = 0;

		while (start < end) {
			temp = a[end];
			a[end] = a[start];
			a[start] = temp;
			start++;
			end--;
		}
		
		for(int i=0;i<a.length;i++) {
			if(a[i] instanceof Object[]) {
				
				Object[] b=(Object[]) a[i];
				int right=b.length-1;
				int left=0;
				
				while (left <= right) {
					temp = b[left];
					b[left] = b[right];
					b[right] = temp;
					left++;
					right--;
				}
			}
		}
		
//		for(Object x: a) {
//			if(x instanceof Object[]) {
//				Object[] c = (Object[])x;
//				System.out.print("{");
//				for(int i=0;i<c.length;i++) {
//					System.out.print(c[i] + " , ");
//				}
//				System.out.print("} ,");
//			}
//			else {
//				System.out.print(x);
//			}
//		}
		
	}
	
	public static void main(String[] args) {
		
		Object a[] = {10, new Object[] {10, 20, 30}, 20, new Object[] {40, 50, 60}, 60};
		
		reverseArray(a, 0, a.length - 1);
//		System.out.println("After Array Rotation Without Inner Arrays:");
		System.out.println(Arrays.deepToString(a));

	}

}
