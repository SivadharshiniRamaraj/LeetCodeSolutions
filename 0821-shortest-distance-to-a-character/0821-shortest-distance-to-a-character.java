class Solution {
    public int[] shortestToChar(String s, char c) {
        int i=0,j=0,k=0;
        int arr[]=new int[s.length()];
        while(i<s.length())
        {
        if(s.charAt(i)==c)
        {
            arr[i]=0;
            i++;
            continue;
        }
        j=i-1;
        k=i+1;
        while(j>=0)
        {
            if(s.charAt(j)==c)
            {
                break;
            }
            j--;
        }
         while(k<s.length())
        {
            if(s.charAt(k)==c)
            {
                break;
            }
            k++;
        }
        if(j<0)
        {
            arr[i]=k-i;
        }
        else if(k==s.length())
        {
            arr[i]=i-j;
        }
        else
        {
            arr[i]=Math.min(i-j,k-i);
        }
        i++;
        }
    return arr;
}
}

