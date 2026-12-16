class Solution {
    public int mySqrt(int x) {
        long mul=1;
        for(long i=1;i<=x;i++)
        {
        mul=i*i;
        if(mul==x)
        {
            return (int)i;
        }
        else if(mul>x)
        {
            return (int)(i-1);
        }
       }
       return x;
    }
}