import java.util.Scanner;
class Q59
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number");
		int n = sc.nextInt();
		
		int count = 0;
		for(int i=1 ; i<=n ; i++)
		{
			for(int j=1 ; j<=5 ; j++)
			{
				count++;
			}
		}
		
		System.out.println("\nTotal Iterations : "+count);
	}
}