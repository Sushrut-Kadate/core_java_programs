class Q36
{
	public static void main(String x[])
	{
		int a[] = {3,4,5};
		
		for(int i=0 ; i<a.length ; i++)
		{
			int fact = 1; 
			int n = a[i];
			while(n > 1)
			{
				fact = fact * n;
				n--;
			}
			a[i] = fact;
		}
		System.out.println("Output Array");
		for(int i=0 ; i<a.length ; i++)
		{
			System.out.printf("%d ",a[i]);
		}
	}
}