package javapractice2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;

public class practise {

	public static void main(String[] args) {
	
		 
	ArrayList<Integer> arr = new ArrayList<>(List.of(1,2,3,2,1));
	ArrayList<Integer> arr1 = new ArrayList<>(new LinkedHashSet<>(arr));
	
	System.out.print(arr1);

}
}



