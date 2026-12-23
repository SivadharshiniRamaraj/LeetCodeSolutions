class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        HashSet<Integer> h = new HashSet<>();

        int left = 0;

        for(int right = 0; right < nums.length; right++)
        {
            if(h.contains(nums[right]))
            {
                return true;
            }

            h.add(nums[right]);

            if(right-left >= k)
            {
                h.remove(nums[left]);
                left++;
            }
        }

        return false;
    }
}