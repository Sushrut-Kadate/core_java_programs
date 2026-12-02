import java.util.Scanner;
class Fsliding6
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] a = new int[n];
		
		System.out.println("enter the array elements");
		for(int i=0 ; i<a.length ; i++)
		{
			a[i] = sc.nextInt();
		}
		
		int k=4;
		int count =0;
		int[] even = new int[a.length];
		
		for(int i=0 ; i<k ; i++)
		{
			even[i] =  a[i];
			if(even[i] % 2 == 0)
			{
				count++;
			}
		}
		
		System.out.println(count);
		for(int i=k ; i<a.length ; i++) // sliding windows
		{
			even[i] = a[i] - a[i-k];
			if(even[i] % 2 == 0)
			{
				count++;
			}
		System.out.println(count);
		}		
	}
}