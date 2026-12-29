package terminal_operation;

import java.util.List;


public class prime {

	public static void main(String[] args) {

      List<Integer>list=List.of(54,45,47,89,78,42,56,43,42,45);
      list.stream()
      .filter((i)->{return i>40;})
      .forEach((i)->{ System.out.println(i); });
      
      
      
		
	}

}
