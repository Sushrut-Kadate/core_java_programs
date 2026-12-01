class Fsliding1
{
	public static void main(String x[])
	{
		int a[] = {2,1,5,1,3,2,6};
		int k=3;
		int windowSum = 0;
		
		// create first window 
		for(int i=0 ; i<k ; i++)
		{
			windowSum = windowSum + a[i];
		}
		
		//initialize that first window is current max sum
		int best = windowSum;
		
		// slide window from i=k i.e from index 2 to a.length 
		// formula - sum = sum + a[i] - a[i-k]
		for(int j=k ; j<a.length ; j++)
		{
			windowSum = windowSum + a[j] - a[j-k];
			
			// compare after sliding if the sum is greater than current max sum
			if(windowSum > best)
			{
				best = windowSum;
			}
		}
			
		// print the max sum 
		System.out.println("MAX Sum of 3 consecutive elements "+windowSum);
	}
}