import java.util.Scanner;
class Q61
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number");
		int n = sc.nextInt();
		int count = 0;
		
		for(int i=n ; i>1 ; i/=2)  
		{
			System.out.print(i+" ");
			count++;
		}
		
		System.out.println("Total Steps : "+count);
	}
}