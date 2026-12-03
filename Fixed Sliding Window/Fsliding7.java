class Fsliding7
{
	public static void main(String x[])
	{
		int[] a = {2,3,4,6,7,8,10};
		int k = 3;
		int oddCount = 0;
		
		for(int i=0 ; i<k ; i++)
		{
			if(a[i] % 2 != 0)
			{
				oddCount++;
			}
		}
		System.out.println("Window 1 ="+oddCount + " ");
		int z = 1;
		for(int i=k ; i<a.length ; i++)
		{
			if(a[i] % 2 != 0)
			{
				oddCount++;
			}
			if(a[i-k] % 2 != 0)
			{
				oddCount--;
			}
			z++;
			System.out.println("window "+z+" ="+oddCount + " ");
		}
	}
}