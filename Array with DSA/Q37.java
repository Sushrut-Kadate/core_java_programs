class Q37
{
	public static void main(String x[])
	{
		int a[] = {2,5,6,9,11};
		
		int count = 0;
		
		for(int i=0 ; i<a.length ; i++)
		{
			boolean flag = true;
			for(int j=2 ; j <= (a[i]/2) ; j++ )
			{
				if(a[i] % j == 0 )
				{
					flag = false;
					break;
				}
			}
			
			if(flag)
			{
				count++;
			}
		}
		
		System.out.println("Count of Prime Numbers : "+count);
	}
}