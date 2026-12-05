/*

Q6. Longest Subarray with At Most K Zeros
Problem Description:
Given a binary integer array containing only 0 and 1, find the maximum length of a contiguous subarray containing at most K zeros.
Explanation:
1. Expand the window by adding elements.
2. Count the number of zeros.
3. If the zero count exceeds K, shrink the window from the left.
4. Maintain the maximum valid window length.
5. Return the result.
Example:
Input:
arr = [1, 1, 0, 0, 1, 1, 1, 0]
K = 2
Output:
7
Explanation:
The subarray [1, 1, 0, 0, 1, 1, 1] contains two zeros and has length 7.

*/

class Dslid6
{
	public static void main(String x[])
	{
		int[] a = {1,1,0,0,1,1,1,0};
		int left = 0; int best = 0;
		int start = -1; int end = -1;
		int count = 0; int k = 2;
		
		for(int right=0; right<a.length; right++)
		{
			if(a[right] == 0)
			{
				count++;
			}
			
			while(count > k)
			{
				if(a[left] == 0)
				{
					count--;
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
			System.out.println("longest subarray length : "+best);
			System.out.println("start : "+start+" "+" end : "+end);
			System.out.println("elements");
			for(int i=start; i<=end; i++)
			{
				System.out.print(a[i]+" ");
			}
		}
	}
}