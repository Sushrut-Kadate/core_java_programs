/*

Q3. Longest Subarray Containing At Most K Even Numbers
Problem Description:
Given an integer array and an integer K, find the maximum length of a contiguous subarray containing at most K even numbers.
Explanation:
1. Expand the window by moving the right pointer.
2. Whenever an even number enters the window, increase the even-number count.
3. If the count exceeds K, shrink the window from the left.
4. Decrease the count whenever an even number leaves the window.
5. Maintain the maximum window length.
Example:
Input: arr = [1, 2, 3, 4, 5, 6, 7]
K = 2
Output:5
Explanation: The subarray [2, 3, 4, 5, 6] contains exactly two even numbers and has length 5.

*/

class Dslid3
{
	public static void main(String x[])
	{
		int[] a = {1,2,3,4,5,6,7};
		int k = 2;
		int left = 0; int right = 0;
		int evenCount = 0; int best = 0;
		int length = 0;
		int start = -1; int end = -1;
		
		for(right=0; right<a.length; right++)
		{
			if(a[right] % 2 ==0)
			{
				evenCount++;
			}
			
			while(evenCount > k)
			{
				if(a[left] % 2 == 0)
				{
					evenCount--;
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
		
		if(0 == best)
		{
			System.out.println(0);
		}
		else
		{
			System.out.println("max length = "+best);
			System.out.println("start : "+start+" end : "+end);
			System.out.println("Elements : ");
			for(int i=start ; i<=end ; i++)
			{
				System.out.println(a[i]+" ");
			}
		}
	}
}