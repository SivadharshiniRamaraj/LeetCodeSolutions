class Solution {
    public int[] sortedSquares(int[] nums) {
        int i=0,j=nums.length-1,k=nums.length-1;
        int arr[]=new int[nums.length];
        while(i<=j)
        {
            if(nums[i]*nums[i]>nums[j]*nums[j])
            {
            arr[k]=nums[i]*nums[i];
            i++;
            }
            else
            {
            arr[k]=nums[j]*nums[j];
            j--;
            }
            k--;
        }
   return arr;
    }
}