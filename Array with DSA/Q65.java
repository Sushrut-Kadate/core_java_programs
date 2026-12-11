class Q65
{


	public static void main(String x[])
	{
		int n = 12345;
		int temp = n;
		int count =0;
		
		while(temp >= 1)
		{
			int digit = temp % 10;
			temp = temp / 10;
			count++;
		}
		System.out.println("Digits : "+count);
	}
}