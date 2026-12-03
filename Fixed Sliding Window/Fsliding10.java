class Fsliding10
{
	public static void main(String x[])
	{
		int[] a = {1,3,2,5,4,6,2,7};
		int k = 4;
		int min = a[0];
		
		for(int i=1 ; i<k ; i++)
		{
			if(a[i] < min)
			{
				min = a[i];
			}
		}
		
		System.out.println(min);
		
		for(int i=k ; i<a.length ; i++)
		{
			int start = i-k+1;
			min = a[start];
			for(int j=start ; j<=i ; j++)
			{
				if(a[j] < min)
				{
					min = a[j];
				}
			}
			
			System.out.println(min);
		}
	}
}