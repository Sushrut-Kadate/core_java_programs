import java.util.Scanner;
class Q62
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number");
		int n = sc.nextInt();
		
		for(int i=1 ; i<=n ; i*=2)
		{
			System.out.print(i+" ");
		}
	}
}