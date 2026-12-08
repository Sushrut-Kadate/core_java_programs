class Q48
{
	public static void main(String x[])
	{
		int a1[] = {1,2,3,4,5};
		int a2[] = {6,7,8,9,10};
		
		int merge[] =  new int[a1.length + a2.length];
		int m = 0 ;
		for(int i=0 ; i<a1.length ; i++)
		{
			merge[m] = a1[i];
			m++;
		}
		
		for(int j=0 ; j<a2.length ; j++)
		{
			merge[m] = a2[j]; 
			m++;
		}
	
		System.out.println("Merged Array");
		for(int k=0 ; k<merge.length ; k++)
		{
			System.out.printf("%d\t",merge[k]);
		}
	}
}