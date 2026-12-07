/*

Q7. Longest Subarray with At Most K Negative Numbers
Problem Description:

Given an integer array containing positive, negative, and zero values, find the maximum length of a contiguous subarray containing at most K negative numbers.

Explanation:
1. Expand the window from the right.
2. Count negative numbers.
3. If the negative count exceeds K, shrink the window from the left.
4. Update the maximum window length whenever the condition is satisfied.
5. Return the maximum length.
Example:

Input:
arr = [2, -1, 3, 4, -2, 5, 6]
K = 1
Output:
4
Explanation:
The subarray [3, 4, -2, 5] contains one negative number and has length 4.

*/
class Dslid7
{
	public static void main(String x[])
	{
		int[] a = {2,-1,3,4,-2,5,6};
		int k = 1; int best = 0;
		int start = -1; int end = -1; int count = 0; int left = 0;
		
		for(int right=0; right<a.length; right++)
		{
			if(a[right] < 0)
			{
				count++;
			}
			
			while(count > k)
			{
				if(a[left] < 0)
				{
					count--;
				}
				left++;
			}
			
			int length = right - left + 1;
			if(length > best )
			{
				best = length;
				start = left;
				end = right;
			}
		}
		
		if(best == 0)
		{
			System.out.println(0);
		}
		else
		{
			System.out.println("length of longest subarray : "+best);
			System.out.println("start : "+start+" "+" end : "+end);
			System.out.println("elements");
			for(int i=start; i<=end; i++)
			{
				System.out.print(a[i]+" ");
			}
		}
	}
}