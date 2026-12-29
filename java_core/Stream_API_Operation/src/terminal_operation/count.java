package terminal_operation;

import java.util.List;

public class count {

	public static void main(String[] args) {


 List<Integer>list=List.of(12,12,14,17,19,14,18,12,17,13,14);
 
long l= list.stream()
.distinct()
 .count();
System.out.println(l);
	}

}

