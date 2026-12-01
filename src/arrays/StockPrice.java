package arrays;

public class StockPrice {

	public static void main(String[] args) {
		int[] a= {10,2,9,6,5,7,19};
		
		String[] day= {"Sunday","Monday","Tuesday","Wednesday","Thursday","Friday","Saturday"};
		
		String buyDay="",sellDay="";
		
		int max=0;
		for(int i=0;i<a.length-1;i++) {
			for(int j=i+1;j<a.length;j++) {
				int temp=a[j]-a[i];
				if(temp>max) {
					max=temp;
					buyDay=day[i];
					sellDay=day[j];
				}				
			}			
		}
		System.out.println("Maximum Profit:" + max);
		System.out.println("Buy Day:" + buyDay);
		System.out.println("Sell Day:" + sellDay);
	}

}
