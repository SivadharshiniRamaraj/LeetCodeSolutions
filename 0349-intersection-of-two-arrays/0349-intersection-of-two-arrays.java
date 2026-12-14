class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> h = new HashSet<>();

        for(int i : nums1) {
            h.add(i);
        }

        HashSet<Integer> res = new HashSet<>();

        for(int i : nums2) {
            if(h.contains(i)) {
                res.add(i);
            }
        }

        int[] ans = new int[res.size()];
        int k = 0;

        for(int i : res) {
            ans[k++] = i;
        }

        return ans;
    }
}


// class Solution {
//     public int[] intersection(int[] nums1, int[] nums2) {
//         Arrays.sort(nums1);
//         Arrays.sort(nums2);

//         HashSet<Integer> h = new HashSet<>();
//         int i = 0, j = 0;

//         while(i < nums1.length && j < nums2.length) {
//             if(nums1[i] == nums2[j]) {
//                 h.add(nums1[i]);
//                 i++;
//                 j++;
//             }
//             else if(nums1[i] < nums2[j]) {
//                 i++;
//             }
//             else {
//                 j++;
//             }
//         }

//         int[] ans = new int[h.size()];
//         int k = 0;

//         for(int x : h) {
//             ans[k++] = x;
//         }

//         return ans;
//     }
// }