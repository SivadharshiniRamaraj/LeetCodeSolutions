
class Solution {
    public boolean backspaceCompare(String s, String t) {
        List<Character> l1 = new ArrayList<>();
        List<Character> l2 = new ArrayList<>();

        int i=0;

        while(i<s.length())
        {
            if(s.charAt(i)=='#')
            {
                if(!l1.isEmpty())
                    l1.remove(l1.size()-1);
            }
            else
            {
                l1.add(s.charAt(i));
            }
            i++;
        }

        i=0;

        while(i<t.length())
        {
            if(t.charAt(i)=='#')
            {
                if(!l2.isEmpty())
                    l2.remove(l2.size()-1);
            }
            else
            {
                l2.add(t.charAt(i));
            }
            i++;
        }

        return l1.equals(l2);
    }
}
