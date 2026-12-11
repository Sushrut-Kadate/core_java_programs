import java.util.Scanner;
class Q60
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the input");
		int n = sc.nextInt();
		
		int count = 0;
		for(int i=1 ; i<=n ; i++)
		{
			for(int j=1 ; j<=n ; j++)
			{
				System.out.print("* ");
				count++;
			}
			System.out.println();
		}
		
		System.out.println("\nTotal Operations : "+count);
	}
}