class Q38
{
	public static void main(String x[])
	{
		int a[] = {6,28,10,12,496};
		int count = 0;
		for(int i=0 ; i<a.length ; i++)
		{
			int sum = 1;
			
			for(int j=2 ; j < a[i] ; j++)
			{
				if(a[i] % j == 0)
				{
					sum += j;
				}
			}
			if(sum == a[i])
			{
				count++;
			}
		}
		System.out.println("Count of Perfect Numbers ="+ count);
	}
}