class Solution {
    public int strStr(String haystack, String needle) {
        int i=0,k=0,j=0;
        while(i<=haystack.length()-needle.length())
        {
            j=i;
            k=0;
            while(k<needle.length() && haystack.charAt(j)==needle.charAt(k))
            {
                j++;
                k++;
            }
            if(k==needle.length())
            {
                return i;
            }
            i++;
        }
        return -1;
    }
}