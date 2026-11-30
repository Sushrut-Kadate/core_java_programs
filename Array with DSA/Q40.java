import java.util.*;
class Q40
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		int a[] = new int[5];
		System.out.println("Enter the Array Elements ");
		
		for(int i=0 ; i<a.length ; i++)
		{
			a[i] =  sc.nextInt();
		}
		
		System.out.println("Array before sorting");
		for(int i=0 ; i<a.length ; i++)
		{
			System.out.printf("%d\t",a[i]);
		}
		
		// sorting
		for(int i=0 ; i<a.length ; i++)
		{
			for(int j=(i+1) ; j<a.length ; j++)
			{
				if(a[i] > a[j])
				{
					int temp = a[i];
					a[i] = a[j];
					a[j] = temp;
				}
			}
		}
		
		System.out.println("\nArray after sorting : Ascending Order");
		for(int i=0 ; i<a.length ; i++)
		{
			System.out.printf("%d\t",a[i]);
		}
		
		System.out.println("\nArray after sorting : Descending Order");
		for(int i=a.length-1 ; i>=0 ; i--)
		{
			System.out.printf("%d\t",a[i]);
		}
	}
}