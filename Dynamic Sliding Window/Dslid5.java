/*
Q5. Longest Subarray with Sum Equal to K (Positive Integers)
Problem Description:
Given an array of positive integers and an integer K, find the maximum length of a contiguous subarray whose sum is exactly equal to K.
If no valid subarray exists, return 0.
Explanation:
1. Expand the window by adding elements.
2. If the sum becomes greater than K, shrink the window from the left.
3. If the sum becomes equal to K, calculate the window length.
4. Continue searching for a longer valid subarray.
5. Return the maximum length.
Example:
Input:
arr = [1, 2, 1, 1, 1, 3, 2]
K = 5
Output: 5
Explanation:
The subarray [1, 2, 1, 1] has sum 5 and length 4.
The subarray [1, 1, 3] also has sum 5 and length 3.
The maximum length is 4.
Correct Output: 4

*/

class Dslid5
{
	public static void main(String x[])
	{
		int[] a = {1,2,1,1,1,3,2};
		int k=5;
		int left = 0; int start= -1; int end= -1;
		int windowSum = 0; int best = 0;
		
		for(int right=0; right<a.length; right++)
		{
			windowSum += a[right];
			
			while(windowSum > k)
			{
				windowSum -= a[left];
				left++;
			}
			int length = right - left + 1;
			if((windowSum == k) && (length > best) )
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
			System.out.println("length of longest subarray with sum == k : "+best);
			System.out.println("start : "+start+" "+" end : "+end);
			System.out.println("elements");
			for(int i=start; i<=end; i++)
			{
				System.out.print(a[i]+" ");
			}
		}
	}
}