class Solution {
    public String reverseOnlyLetters(String s) {
        int i=0,j=s.length()-1;
        char t[]=s.toCharArray();
        while(i<j)
        {
            while(i<s.length() && !Character.isLetter(t[i]))
            {
               i++;
            }
            while(j>=0 && !Character.isLetter(t[j]))
            {
                j--;
            }
            if(i<j)
            {
            char temp=t[j];
            t[j]=t[i];
            t[i]=temp;
            i++;
            j--;
            }
        }
        return new String(t);
    }
}