package javapractice2;

import java.util.LinkedList;

public class Linklist {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      LinkedList<String> f = new LinkedList<>();
      f.add("Mango");
      f.add("Chiku");
      
      f.addFirst("Orange");
      f.addLast("Apple");
      
      System.out.println(f);
      
      String firstfruit = f.getFirst();
      System.out.println(firstfruit);
      
      int size = f.size();
      System.out.println(size);
	}

}
