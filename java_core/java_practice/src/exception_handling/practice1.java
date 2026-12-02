package exception_handling;
import java.util.Scanner;
public class practice1 {

	public static  void main(String[] args) {

		Scanner sc= new Scanner (System.in);
		
		System.out.println("enter the number");
		int n=sc.nextInt();
		
		boolean flag=false;
		for(int i=1;i<n;i++)
		{
			for(int j=2;j<n;j++)
			{
				if(n%j==0)
				{
					flag=true;
					break;
				}
			}
		}
		if(!flag)
		{
			System.out.println("prime"+n);
		}
		else
		{
			System.out.println("composite"+n);
		}
		}

	

}
