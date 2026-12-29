package terminal_operation;

import java.util.List;

public class sort_method {

	public static void main(String[] args) {


	
		
		List<Integer>list=List.of(48,45,76,89,12,87,68,72,49);
		
		list.stream()
		.sorted((i ,j)->{return Integer.compare(j, i);})
		.forEach((i)->{System.out.println(i);});
		
	}

}
