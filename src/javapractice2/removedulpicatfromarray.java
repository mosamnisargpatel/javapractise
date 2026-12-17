package javapractice2;



import java.util.Arrays;

public class removedulpicatfromarray {

	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
    
    int[] a = {1,2,2,3};
    int[] b = Arrays.stream(a).distinct().toArray();
    
    for(int i=0; i<b.length;i++)
    {
    	System.out.print(b[i]+" ");
    }
    
    System.out.println();
    
    String[] name = {"Mosam", "Mosam"};
    
   String[] name1 = Arrays.stream(name).distinct().toArray(String[]::new);
   for(int j=0; j<name1.length;j++)
   {
   	System.out.print(name1[j]+" ");
   }

      
	}

}
