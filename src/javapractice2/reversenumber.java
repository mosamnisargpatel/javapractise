package javapractice2;

public class reversenumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int number = 987;
		int reverse = 0;
		
		while(number != 0)
		{
			int num1 = number % 10;
			reverse =  reverse *10 + num1;
			number = number / 10;
			
		}
		
		System.out.print(reverse);

	}

}
