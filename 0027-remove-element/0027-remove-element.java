class Solution {
    public int removeElement(int[] nums, int val) {
        int j=0,i=0;
        while(i<nums.length)
        {
            if(nums[i]!=val)
            {
                int temp=nums[i];
                nums[i]=nums[j];
                nums[j]=temp;
                j++;
                i++;
            }
            else if(nums[i]==val)
            {
                i++;
            }
           
        }
        return j;
    }
}