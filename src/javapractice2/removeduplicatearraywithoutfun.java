package javapractice2;

import java.util.Arrays;

public class removeduplicatearraywithoutfun {

	public static void main(String[] args) throws ArrayIndexOutOfBoundsException  {
		// TODO Auto-generated method stub
	
		int[] a = {1, 2, 3, 2, 5, 4, 3};
		String str1 = "";

		Arrays.sort(a); // {1, 2, 2, 3, 4, 5}

		if (a.length > 0) {
		    str1 = str1.concat(Integer.toString(a[0]));

		    for (int i = 1; i < a.length; i++) {
		        if (a[i] != a[i - 1]) {
		            str1 = str1.concat(Integer.toString(a[i]));
		        }
		    }
		}

		System.out.print(str1); 
	

	}

}
