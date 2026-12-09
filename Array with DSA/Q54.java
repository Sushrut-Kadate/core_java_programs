import java.util.Scanner;
class Q54
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the size of array");
		int size = sc.nextInt();
		
		System.out.println("Enter the elements of array");
		int a[] = new int[size];
		
		for(int i=0 ; i<a.length ; i++)
		{
			a[i] = sc.nextInt();
		}
		
		System.out.println("Enter the target");
		int target = sc.nextInt();
		
		for(int i=0 ; i<a.length-1 ; i++)
		{
			if(a[i] + a[i+1] == target)
			{
				System.out.printf("Indexes :%d\t%d",i,i+1);
			}
		}
	}
}