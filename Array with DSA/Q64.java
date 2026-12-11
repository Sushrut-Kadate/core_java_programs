class Q64
{
	public static void main(String x[])
	{
		int a[] = {3,8,2,9,1};
		int max = a[0];
		
		for(int i=0 ; i<a.length ; i++)
		{
			if(max < a[i])
			{
				max = a[i];
			}
		}
		
		System.out.println("Max : "+max);
	}
}