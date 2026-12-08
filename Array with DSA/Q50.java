class Q50
{
	public static void main(String x[])
	{
		int a[] = {1,2,3,5,1,5,20,2,12,10};
		// output -> unique[] = [3,20,12,10]
		
		boolean visited[] = new boolean[a.length];

		System.out.println("Unique Elements");
		for(int i=0 ; i<a.length ; i++)
		{
			int count = 1;
			if(visited[i])
			{
				continue;
			}
			for(int j=i+1; j<a.length ; j++)
			{
				if(a[i] == a[j])
				{
					count++;
					visited[j]=true;
				}
			}
			
			if(count == 1)
			{
				System.out.printf("%d\t",a[i]);
			}
		}
	}
}