package javapractice2;

import java.util.ArrayList;

public class Arraylist {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<String> f = new ArrayList<>();
		
		f.add("Mongo");
		f.add("Orange");
		f.add("Banana");
		System.out.println(f);
		
		String firstf = f.get(0);
		System.out.println(firstf);
		
		int size = f.size();
		System.out.println(size);
		
		f.remove(2);
		System.out.println(f);
		
		f.set(0, "Apple");
		System.out.println(f);

		for(String fruit : f)
		{
			System.out.print(fruit);
		}
	}

}
