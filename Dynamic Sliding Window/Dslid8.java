/*

Q8. Maximum Sum Subarray with Sum Less Than or Equal to K
Problem Description:
Given an array of positive integers and an integer K, find the maximum possible sum of a contiguous subarray whose sum is less than or equal to K.
Explanation:
1. Expand the window by adding elements.
2. Calculate the current window sum.
3. If the sum exceeds K, remove elements from the left.
4. For every valid window, compare its sum with the maximum sum.
5. Return the maximum valid sum.
Example:

Input:
arr = [2, 1, 5, 2, 3, 2]
K = 7
Output:
7
Explanation:
The subarray [5, 2] has sum 7.
Another valid subarray [2, 3, 2] also has sum 7.
The maximum possible sum is 7.

*/
class Dslid8
{
	public static void main(String x[])
	{
		int[] a = {2,1,5,2,3,2};
		int left = 0; int best = 0;
		int k = 7;	int bestSum = 0;
		int start = -1; int end = -1;
		
		for(int right=0; right<a.length; right++)
		{
			bestSum += a[right];
			
			while(bestSum > k)
			{
				bestSum -= a[left];
				left++;
			}
			if(bestSum > best)
			{
				best = bestSum;
				start = left;
				end = right;
			}
		}
		
		if(best == 0)
		{
			System.out.println("no max sum subarray equals ");
		}
		else
		{
			System.out.println("best sum : "+best);
			System.out.println("start : "+start+" "+" end : "+end);
			System.out.println("elements");
			for(int i=start; i<=end; i++)
			{
				System.out.print(a[i]+" ");
			}
		}
	}
}