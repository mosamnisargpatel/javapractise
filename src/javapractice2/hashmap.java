package javapractice2;

import java.util.HashMap;
import java.util.Map;

public class hashmap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Map<String, Integer> age = new HashMap<>();
		age.put("Mosam",41);
		age.put("Samarth", 2);
		age.put("Nisarg", 40);
		
		System.out.print(age);
		System.out.println();
		age.remove("Mosam");
		System.out.print(age);
		System.out.println();
		if(age.containsKey("Nisarg"))
		{
			System.out.print("contain");
		}
		
		
		
	}

}
