package javapractice2;

import java.util.ArrayList;
import java.util.Arrays;

public class removeduplecatefromarrayusingA_list {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr = {1,2,3,2,4,6,5};
		ArrayList<Integer> a = new ArrayList<>();
		Arrays.sort(arr);
		if(arr.length>0)
		{
			a.add(arr[0]);
		}
		
		for(int i =1; i< arr.length;i++)
		{
			if(arr[i] != arr[i-1])
			{
				a.add(arr[i]);
			}
		}
		System.out.print(a);
		

	}

}
