package arrays;

public class UniqueNumber {

    public static void main(String[] args) {

        int[] a = {6, 7, 2, 6, 3, 7, 1, 6, 7, 7, 6, 8, 8, 8, 6};

        boolean[] b = new boolean[a.length];
        boolean[] printed = new boolean[a.length];

        for (int i = 0; i < a.length; i++) {

            if (b[a[i]]) {

                if (!printed[a[i]]) {
                    System.out.print(a[i] + " ");
                    printed[a[i]] = true;
                }

            } else {
                b[a[i]] = true;
            }
        	  	
//        	if(b[a[i]]) {
//        		System.out.println(a[i]);
//        		b[a[i]]=false;
//        	}
//        	else {
//        		b[a[i]]=true;
//        	}
        }
    }
}
