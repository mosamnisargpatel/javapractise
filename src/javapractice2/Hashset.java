package javapractice2;

import java.util.HashSet;
import java.util.Set;

public class Hashset {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Set<Integer> set = new HashSet<>();
		set.add(11);
		set.add(12);
		
		System.out.print(set);
		
		if(set.contains(15))
		{
			System.out.print("contain");
		}
		

	}

}
