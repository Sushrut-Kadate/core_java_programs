class Q49
{
	public static void main(String x[])
	{
		int a1[] = {1,2,3,4,5};
		int a2[] = {6,7,8,9,10};
		
		// merge array by taking one element from front of a1 and one element
		// from last of a2
		// output = [1,10,2,9,3,8,4,7,5,6]
		int merge[] =  new int[a1.length + a2.length];
		int i = 0; 
		int j = a2.length-1;
		for(int k=0; k<merge.length; k++)
		{
			if(k % 2 == 0 )
			{
				merge[k] = a1[i];
				i++;
			}
			else
			{
				merge[k] = a2[j];
				j--;
			}
		}
		
		System.out.println("Merged Array");
		for(int k=0 ; k<merge.length ; k++)
		{
			System.out.printf("%d\t",merge[k]);
		}
	}
}