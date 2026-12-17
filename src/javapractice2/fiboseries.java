package javapractice2;

public class fiboseries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         int n1 =1;
         int n2 =1;
         int n3;
		for(int i =0; i<=5; i++)
		{
			System.out.print(n1);
			n3 = n1 +n2;
			n2  = n1;
			n1 = n3;
		}
	}

}
