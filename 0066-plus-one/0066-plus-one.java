class Solution {
    public int[] plusOne(int[] digits)
    {
        if(digits[digits.length-1]<9)
        {
            digits[digits.length-1]=digits[digits.length-1]+1;
            return digits;
        }
        else if(digits[digits.length-1]==9)
        {
            digits[digits.length-1]=0;
            int i=digits.length-2;
            while(i>=0)
            {
             if(digits[i]<9)
             {
               digits[i]=digits[i]+1;
               return digits;
             }
             else
             {
              digits[i]=0;
             }
             i--;
            }
            if(i==-1)
            {
                int d[]=new int[digits.length+1];
                int j=digits.length;
                int k=digits.length-1;
                while(k>0)
                {
                    d[j]=digits[k];
                    j--;
                    k--;
                }
                d[0]=1;
                return d;
            }
        }
        return digits;
    }

}