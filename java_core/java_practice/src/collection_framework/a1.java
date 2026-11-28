package collection_framework;

public class a1 {

	public static void main(String[] args) {


		int i=100;
		int j=100;
		
		String s="abc";
		String s1=new String("abc");
		
		System.out.println(i==j);//true//check == primitive same value
		System.out.println(s==s1);//false//check == memory address of object
		System.out.println(s.equals(s1));//true//check the contains of string
	}

}
