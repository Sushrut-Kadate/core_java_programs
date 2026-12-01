import java.util.Scanner;
class Fsliding3
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the array size");
		int n = sc.nextInt();
		
		int a[] = new int[n];
		System.out.println("enter the array elements");
		for(int i=0 ; i<a.length ; i++)
		{
			a[i] = sc.nextInt();
		}
		
		int k = 3;
		int windowSum = 0;
		double avg = 0;
		for(int i=0 ; i<k ; i++)
		{
			windowSum = windowSum + a[i];
			avg = windowSum / k;
		}
		
		System.out.printf("Average %.2f ",avg);
		
		for(int i=k ; i<a.length ; i++)
		{
			windowSum = windowSum + a[i] - a[i-k];
			avg = windowSum/k;
			System.out.printf("%.2f ",avg);
		}
		
	}
}