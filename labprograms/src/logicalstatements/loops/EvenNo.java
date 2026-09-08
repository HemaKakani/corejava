package logicalstatements.loops;

public class EvenNo {

	public static void main(String[] args) {
		int evencount=0;
		int oddcount=0;
		for (int i = 600; i > 200; i = i - 2 ) {
			evencount++;
		}
		System.out.println("Count of even:" + evencount);
		
		for (int i = 599; i > 200; i = i - 2 ) {
			oddcount++;
		}
		System.out.println("Count of odd:" + oddcount);
	}
}
