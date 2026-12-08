class Q42
{


	public static void main(String x[])
	{
		int a[] = new int[] {5,3,10,9,6,13};
		int nextgreater[] = new int[a.length];
		
		for(int i=0 ; i<a.length ; i++)
		{
			nextgreater[i] = -1;
			for(int j=i+1 ; j<a.length ; j++)
			{
				if(a[j] > a[i])
				{
					nextgreater[i] = a[j];
					break;
				}
			}
		}
		
		System.out.println("Next Greater Elements = ");
		for(int i=0 ; i<nextgreater.length ; i++)
		{
			System.out.printf("%d\t",nextgreater[i]);
		}
	}
}