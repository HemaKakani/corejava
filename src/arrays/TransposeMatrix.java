package arrays;

public class TransposeMatrix {

	public static void main(String[] args) {
		int[][] a= {{5,10},{3,9}};
		
		int[][] b=new int[2][2];
		
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a.length;j++) {
				b[j][i]=a[i][j];
				System.out.print(a[i][j]+" ");
			}
//			System.out.print(a[i][j]+" ");
			System.out.println();
		}
//		System.out.println();
		
//		for(int i=0;i<a.length;i++) {
//			for(int j=0;j<a.length;j++) {
//				System.out.print(b[i][j]+" ");
//			}
//			System.out.println();
//		}
		
	}
	

}
