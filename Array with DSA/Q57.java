import java.util.Scanner;
class Q57
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number");
		int n = sc.nextInt();
		int count = 0;
		
		for(int i=1 ; i<=n ; i++)
		{
			System.out.print(i + " ");
			count++;
		}
		
		System.out.println("\nTotal Iterations : "+count);
	}
}