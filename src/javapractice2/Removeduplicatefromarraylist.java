package javapractice2;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Removeduplicatefromarraylist {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
          ArrayList<Integer> withduplicate = new ArrayList<>(List.of(1,2,2,3,4));
          ArrayList<Integer> withoutduplicate = (ArrayList<Integer>) withduplicate.stream().distinct().collect(Collectors.toList());
	       System.out.print(withoutduplicate);
	       
	       List<Integer> fruits = new ArrayList<>(List.of(1,2,2,3,3,4,4));
	       List<Integer> filterfruit =  new ArrayList<>(new LinkedHashSet<>(fruits));

	       System.out.print(filterfruit);
	       
	    		   
	}

}
