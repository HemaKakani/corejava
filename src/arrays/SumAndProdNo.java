package arrays;

public class SumAndProdNo {

	public static void main(String[] args) {
		int[] arr = { 10, 20, 50, 40, 30 };
		int sum = 0;
		int prod = 1;
		for (int n : arr) {
			sum += n;
			prod = prod * n;
		}
		System.out.println("Sum:" + sum);
		System.out.println("Product:" + prod);

	}

}
