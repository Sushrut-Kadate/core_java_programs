class Fsliding8
{
	public static void main(String x[])
	{
		int[] a = {10,20,30,40,50,60,70,80};
		int k = 4;
		int size = 0;
		int firstElement = 0;
		
		for(int i=0 ; i<k ; i++)
		{
			firstElement = a[i];
			break;
		}
		
		System.out.println(firstElement);
		
		for(int i=k ; i<a.length ; i++)
		{
			firstElement = a[i-k+1];
			System.out.println(firstElement);
		}
	}
}