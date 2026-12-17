class Solution {
    public int compress(char[] chars) {
        int i=0,j=1,k=0;
        String s="";
        //char[] a=new char[chars.length];
        while(i<chars.length)
        {
          if(j<chars.length && chars[j]==chars[i])
          {
          j++;
          }
          else
          {
           s+=chars[i];
           if(j-i>1)
           {
           s+=(j-i);
           }
           i=j;
           j++;
          }
        }
        System.out.print(s);
        for(int m=0;m<s.length();m++)
        {
         chars[m]=s.charAt(m);
        }
        return s.length();
    }
}