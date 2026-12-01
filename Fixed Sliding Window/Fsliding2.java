import java.util.*;

class Fsliding2
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter array size");
		int n = sc.nextInt();
		int a[] = new int[n];
		
		for(int i=0 ; i<a.length ; i++)
		{
			a[i] = sc.nextInt();
		}
		
		int windowSum = 0;
		int k=2;
		for(int i=0 ; i<k ; i++)
		{
			windowSum = windowSum + a[i];
		}
		
		int min = windowSum;
		
		for(int i=k ; i<a.length ; i++)
		{
			windowSum = windowSum + a[i] - a[i-k];
			if(windowSum < min)
			{
				min = windowSum;
			}
		}
		
		System.out.println("min sum of subarray elements "+min);
	}
}