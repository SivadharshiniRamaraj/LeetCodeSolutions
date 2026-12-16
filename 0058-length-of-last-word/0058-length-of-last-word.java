class Solution {
    public int lengthOfLastWord(String s) {
        int i=s.length()-1;
        int j=s.length()-1;
        int c=0;
        while(!Character.isLetter(s.charAt(j)))
        {
            j--;
        }
        while(j>=0 && s.charAt(j)!=' ')
        {
        c++;
        j--;
        }
        return c;
    }
}