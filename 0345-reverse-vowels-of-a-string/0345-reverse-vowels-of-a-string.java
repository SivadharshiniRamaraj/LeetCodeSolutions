class Solution {
    public String reverseVowels(String s) {
        int i=0,j=s.length()-1;
        char[] chars = s.toCharArray();
        while(i<j)
        {
            while(i<j && !String.valueOf(chars[i]).matches("(?i)[aeiouAEIOU]"))
            {
             i++;
            }
            while(i<j && !String.valueOf(chars[j]).matches("(?i)[aeiouAEIOU]"))
            {
             j--;
            }
            char temp=chars[j];
            chars[j]=chars[i];
            chars[i]=temp;
            i++;
            j--;

        }
        String result=new String(chars);
        return result;
    }

}