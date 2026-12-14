class Solution {
    public boolean isHappy(int n) {
        int mul=1,sum=0,m;
        HashSet<Integer> s=new HashSet<>();
        while(n>0)
        {
            m=n%10;
            sum+=m*m;
            n=n/10;
            if(n==0)
            {
                if(s.contains(sum))
                {
                    return false;
                }
                if(sum==1)
                {
                    return true;
                }
                s.add(sum);
                n=sum;
                sum=0;
            }
        }
        return false;
    }
}