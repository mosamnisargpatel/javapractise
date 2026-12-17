package javapractice2;

public class pattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         int sum = 2;
		for(int i = 1; i<= 3; i++)
		{ 
			sum = sum+2;
			for(int j=1; j<= 3 - i; j++)
			{
				System.out.print(" ");
			}
			for(int k = 2+2;k<= sum ; k++)
			{
				System.out.print("*");
			}
			
		
			
			System.out.println();
		}
	}

}
