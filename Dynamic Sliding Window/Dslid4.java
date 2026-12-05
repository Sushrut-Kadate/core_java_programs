/*
Q4. Longest Subarray with At Most K Distinct Integers
Problem Description:
Given an integer array and an integer K, find the maximum length of a contiguous subarray containing at most K distinct integers.
Explanation:
1. Maintain a frequency dictionary for elements in the current window.
2. Expand the window by adding elements from the right.
3. If the number of distinct integers exceeds K, shrink the window.
4. Decrease the frequency of elements leaving the window.
5. Remove elements from the dictionary when their frequency becomes zero.
6. Return the maximum window length.
Example:

Input:
arr = [1, 2, 1, 2, 3, 2, 2]
K = 2
Output: 4
Explanation:
The longest valid subarray is [1, 2, 3, 2]? This contains three distinct elements, so it is invalid.
The correct longest valid subarray is [3, 2, 2] with length 3, or [1, 2, 1, 2] with length 4.
Output: 4

*/

class Dslid4
{
	public static void main(String x[])
	{
		int[] a = {1,2,1,2,3,2,2};
		int k = 2;
		int left = 0;
		int start =-1; int end = -1;
		int length = 0; int best = 0;
		int maxValue = 0;
		int distinct = 0;
		
		for(int i=0; i<a.length; i++)
		{
			if(a[i] > maxValue)
			{
				maxValue = a[i];
			}
		}
		
		int[] freq = new int[maxValue+1];
		
		for(int right=0 ; right<a.length ; right++)
		{
			if(freq[a[right]] == 0)
			{
				distinct++;	
			}
			freq[a[right]]++;
			
			while(distinct > k)
			{
				freq[a[left]]--;
				if(freq[a[left]] == 0)
				{
					distinct--;
				}
				left++;
			}
			length = right - left + 1;
			if(length > best)
			{
				best = length;
				start = left;
				end = right;
			}
		}
		
		if(best == 0)
		{
			System.out.println("no longest subarray with atmost k distinct int found");
		}
		else
		{
			System.out.println("longest length of subarray : "+best);
			System.out.println("start : "+start+" "+"end : "+end);
			System.out.println("elements");
			for(int i=start; i<=end; i++)
			{
				System.out.print(a[i]+" ");
			}
		}
	}
}