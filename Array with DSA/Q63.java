import java.util.Scanner;
class Q63
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the size of array");
		int n = sc.nextInt();
		
		int a[] = new int[n];
		System.out.println("enter the elements of array");
		for(int i=0 ; i<a.length ; i++)
		{
			a[i] = sc.nextInt();
		}
		
		int sum = 0;
		for(int i=0; i <a.length ; i++)
		{
			sum += a[i];
		}
		System.out.println("Sum : "+sum);
	}
}