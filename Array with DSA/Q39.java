class Q39
{
	public static void main(String x[])
	{
		int a[] = {0,1,3,4,5,6,7,9};
		for(int i=0 ; i<a.length ; i++)
		{
			if(a[i+1] - a[i] > 1)
			{
				System.out.println("Smallest Missing Element "+(a[i]+1));
				break;
			}
		}
	}
}