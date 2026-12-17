package javapractice2;

public class reversestring1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         String name = "Mosam";
         
         for (int i = name.length() - 1; i >= 0; i--)
         {
        	 System.out.print(name.charAt(i));
         }
	}

}
