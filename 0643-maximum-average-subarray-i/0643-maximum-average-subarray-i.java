class Solution {
    public double findMaxAverage(int[] nums, int k) {
      double max=Integer.MIN_VALUE;
      int l=0;
      long sum=0;
      for(int r=0;r<nums.length;r++)
      {
        if(r-l+1>k)
        {
            sum-=nums[l];
            sum+=nums[r];
            l++;
        }
        else
        {
        sum+=nums[r];
        }
        if(r-l+1==k)
        {
        max=Math.max(max,sum);
        }
      }
      return max/k;
    }
}