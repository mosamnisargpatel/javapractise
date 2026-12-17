package javapractice2;

public class objectarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         Object[][] data =  new Object[2][2];
         
         data[0][0] = "Mosam";
         data[0][1] = "Patel";
         
        data[1][0] = "Samarth";
         data[1][1] = "Nisarg";
         
         int row = data.length;
         int col = data[0].length;
         
         for(int i = 0; i< row; i++)
         {
        	 for(int j = 0; j <col; j++)
        	 {
        		 System.out.print(data[i][j]);
        	 }
        	 
        	 System.out.println();
         }
        	 
         
	}

}
