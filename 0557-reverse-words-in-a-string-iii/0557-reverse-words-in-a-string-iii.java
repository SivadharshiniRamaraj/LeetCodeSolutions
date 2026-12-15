class Solution {
    public String reverseWords(String s) {
        int i=0,j=0,n=0,l=0;
        char a[]=s.toCharArray();
        while(i<s.length())
        {
            if(a[j]==' ' || j==s.length()-1)
            {
                if(j==s.length()-1)
                {
                    j++;
                }
                n=j+1;
                l=j+1;
                j=j-1;
                while(i<j)
                {
                    char temp = a[j];
                    a[j]=a[i];
                    a[i]=temp;
                    i++;
                    j--;
                }
                i=n;
                j=l;
            }
            else
            {
                  j++;
            }
        }
        String k=new String(a);
        return k;
    }
}