class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> h=new HashSet<>();
        int l=0,m=0;
        while(m<nums2.length)
        {
        l=0;
        while(l<nums1.length)
        {
            if(nums1[l]==nums2[m])
            {
            h.add(nums2[m]);
            break;
            }
            l++;
        } 
        m++;                                   
        }
        Integer[] a=h.toArray(new Integer[0]);
        int[] intArray = new int[a.length];

       for (int i = 0; i < a.length; i++) {
          intArray[i] = a[i];
       }
     return intArray;
    }
}