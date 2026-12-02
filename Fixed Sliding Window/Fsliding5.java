import java.util.Scanner;
class Fsliding5
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int a[] = new int[n];
		
		System.out.println("enter the array elements");
		for(int i=0 ; i<a.length ; i++)
		{
			a[i] = sc.nextInt();
		}
		
		int target = 9;
		int k = 3;
		int windowSum = 0;
		int count = 0;
		
		for(int i=0 ; i<k ; i++)
		{
			windowSum += a[i];
		}
		
		if(windowSum == target)
		{
			++count;
		}
		
		for(int i=k ; i<a.length ; i++)
		{
			windowSum += a[i] - a[i-k];
			if(windowSum == target)
			{
				++count;
			}
		}
		
		System.out.println("no of windows whose sum is 9 : "+count);
	}
}