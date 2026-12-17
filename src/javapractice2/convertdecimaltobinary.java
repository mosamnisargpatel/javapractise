package javapractice2;

public class convertdecimaltobinary {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      int decimal = 11;
   //  String binary1 = Integer.toBinaryString(decimal) ;
     //System.out.println(binary1);
      
     int binary = 0;
     String binary3="";
      while(decimal > 0)
      {
    	  int reminder = decimal % 2;
    	   binary = reminder;
    	  decimal = decimal /2;
    	  String binary2 = Integer.toString(binary);
    	 binary3 = binary3.concat(binary2);
    	   
           
      }
  
     for(int i = binary3.length()-1; i >=0 ;i--)
     {
    	 System.out.print(binary3.charAt(i));
     }
      
   //  
     
     
    // for (int i = str.length()-1; i>=0; i--)
     //{
    	// System.out.println(str.charAt(i));
    // }
     
     
   //   StringBuilder binary = new StringBuilder();
     // while(decimal > 0)
      //{
    	//  int reminder = decimal % 2;
    	  //binary.append(reminder);
    	  //decimal = decimal / 2;
    	
   //   }
     // System.out.print(binary.reverse().toString());
      
	}

}
