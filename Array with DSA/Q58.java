import java.util.Scanner;
class Q58
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number");
		int n = sc.nextInt();
		int count = 0;
		
		for(int i=2 ; i<=n ; i+=2)
		{
			System.out.printf(i+" ");
			count++;
		}
		
		System.out.println("\nTotal Iterations : "+count);
	}
}