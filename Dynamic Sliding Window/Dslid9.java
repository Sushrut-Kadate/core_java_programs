/*
Q9. Longest Subarray with At Most K Different Even Numbers
Problem Description:
Given an integer array and an integer K, find the maximum length of a contiguous subarray containing at most K distinct even numbers.
Odd numbers can appear any number of times.
Explanation:
1. Maintain a frequency dictionary for even numbers.
2. Expand the window from the right.
3. If an even number enters the window, update its frequency.
4. If the number of distinct even integers exceeds K, shrink the window from the left.
5. Remove even numbers from the dictionary when their frequency becomes zero.
6. Track the maximum window length.
Example:

Input:
arr = [1, 2, 3, 4, 2, 5, 6, 7]
K = 2
Output:
6
Explanation:
The subarray [2, 3, 4, 2, 5, 6] contains three distinct even numbers: 2, 4, and 6.
It is invalid.
The longest valid subarray is [1, 2, 3, 4, 2, 5], containing two distinct even numbers, with length 6.

*/
class Dslid9
{
	public static void main(String x[])
	{
		int[] a = {1,2,3,4,2,5,6,7};
		int k = 2; int distinct = 0;
		int best = 0; int start = -1; int end = -1;
		int left = 0;
 		
		int maxValue = 0;
		for(int i=0; i<a.length; i++)
		{
			if(a[i] > maxValue)
			{
				maxValue = a[i];
			}
		}

		int[] frequency = new int[maxValue+1];
		for(int right=0; right<a.length; right++)
		{
			if((a[right] % 2 == 0) && frequency[a[right]] % 2 == 0)
			{
				distinct++;
			}
			
			frequency[a[right]]++;
			
			while(distinct > k)
			{
				frequency[a[left]]--;
				if((a[left] % 2 == 0) && frequency[a[left]] % 2 == 0)
				{
					distinct--;
				}
				left++;
			}
			
			int length = right - left + 1;
			if(length > best)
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