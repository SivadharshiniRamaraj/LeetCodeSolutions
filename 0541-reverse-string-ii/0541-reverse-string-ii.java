class Solution {
    public String reverseStr(String s, int k) {
        int i=0,j=k-1;
        char a[]=s.toCharArray();
        while(i<s.length())
        {
        if(s.length()-i>=k)
        {
        int t=i,m=j;
        while(t<m)
        {
        char temp = a[m];
        a[m]=a[t];
        a[t]=temp;
        t++;
        m--;
        }
        i=i+(2*k);
        j=j+(2*k);
        }
        else 
        {
            j=s.length()-1;
            while(i<j)
            {
                char temp=a[j];
                a[j]=a[i];
                a[i]=temp;
                i++;
                j--;
            }
            break;
        }
        }
        String str=new String(a);
        return str;
    }
}