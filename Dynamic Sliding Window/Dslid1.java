/*
Q1. Maximum Length Subarray with Sum Less Than or Equal to K
Problem Description:
Given an array of positive integers and an integer K, find the maximum length of a contiguous subarray whose sum is less than or equal to K.

Explanation:
1. Start with an empty window.
2. Expand the window by adding elements from the right.
3. If the window sum becomes greater than K, remove elements from the left.
4. Calculate the window length whenever the sum is valid.
5. Return the maximum length.
Example:
Input:
arr = [2, 1, 3, 2, 1, 1]
K = 5
Output:3

Explanation:
The valid subarrays include [2, 1, 1], [1, 3, 1] and [3, 2].
The maximum valid length is 3.

*/

class Dslid1
{
	public static void main(String x[])
	{
		int[] a = {2,1,3,2,1,1};
		int k = 5; // target sum <=K 
		int left = 0;
		int right = 0;
		int best = 0;
		int sum = 0;
		int start = -1; int end = -1;
		
		for(right = 0; right < a.length; right++)
		{
			sum += a[right];
			
			while(sum > k )
			{
				sum -= a[left];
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
			System.out.println("no maximun length subarray exists");
		}
		else
		{
			System.out.println("max length = "+best);
			System.out.println("start = "+start+" "+"end = "+end);
		}
	}
}