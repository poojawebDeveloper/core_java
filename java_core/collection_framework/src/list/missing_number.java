package list;

import java.util.*;
public class missing_number {

	public static void main(String[] args) {


		 ArrayList<Integer> list = new ArrayList<Integer>();

	        list.add(1);
	        list.add(2);
	        list.add(3);
	        list.add(5);
	        list.add(6);
	        list.add(7);
	        
	        System.out.println(list);
	        
	       
	        for(int n=1;n<7;n++)
	        {
	        	boolean missing=false;
	        	for(int j=0;j<list.size();j++)
	        	{
	        		int num2=list.get(j);
	        		if(n==num2)
	        		{
	        			missing=true;
	        			break;
	        		}
	        	}
	        	if(!missing)
		        {
		        	System.out.println(n);
		        }
	        }
	        

	}

}
