/*
Q2. Minimum Length Subarray with Sum Greater Than or Equal to K
Problem Description:
Given an array of positive integers and a target value K, find the minimum length of a contiguous subarray whose sum is greater than or equal to K.
If no such subarray exists, return 0.
Explanation:
1. Expand the window by adding elements.
2. Calculate the current window sum.
3. When the sum becomes greater than or equal to K, record the window length.
4. Shrink the window from the left to find a smaller valid subarray.
5. Return the minimum length.
Example:
Input:
arr = [2, 3, 1, 2, 4, 3]
K = 7
Output:2

Explanation: The subarray [4, 3] has a sum of 7 and length 2.

*/

class Dslid2
{
	public static void main(String x[])
	{
		int[] a = {2,3,1,2,4,3};
		int n = a.length;
		int best = n+1;
		
		int left = 0; int right = 0;
		int k = 7;
		int sum = 0; int length = 0;
		int startIdx = -1 , endIdx = -1;
		
		for(right = 0; right < a.length ; right++)
		{
			sum += a[right];
			
			while(sum >= k)
			{
				length = right - left + 1;
				if(length < best)
				{
					best = length;
					startIdx = left;
					endIdx = right;
				}
				sum -= a[left];
				left++;
			}
		}
		
		if(best == n+1)
		{
			System.out.println(0);
		}
		else
		{
			System.out.println("min length = "+best);
			System.out.println("start index = "+startIdx+" end index = "+endIdx);
		}
	}
}