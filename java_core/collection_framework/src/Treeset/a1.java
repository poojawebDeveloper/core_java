package Treeset;

import java.util.TreeSet;
public class a1 {

	public static void main(String[] args) {

		
		TreeSet<Integer>tree= new TreeSet<Integer>();
		
		tree.add(8);
		tree.add(4);
		tree.add(3);
		tree.add(48);
		//tree.add(null);
		tree.add(4);//not allow duplicate element
		
		
		System.out.println(tree);
	}

}
