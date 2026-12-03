class Fsliding9
{
	public static void main(String x[])
	{
		int[] a = {1,3,2,5,4,6,2,7};
		int k = 3;
		int max = a[0];
	
		for(int j=1 ; j<k ; j++)
		{
			if(a[j] > max)
			{
				max = a[j];
			}
		}
		
		System.out.println(max);
		
		for(int i=k ; i<a.length ; i++)
		{
			int start = i-k+1;
			max = a[start];
			
			for(int j=start ; j<=i ; j++)
			{
				if(a[j] > max)
				{
					max = a[j];
				}
			}
			System.out.println(max);
		}
	}
}