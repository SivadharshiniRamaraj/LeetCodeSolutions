
class Solution {
    public boolean backspaceCompare(String s, String t) {
        // List<Character> l1 = new ArrayList<>();
        // List<Character> l2 = new ArrayList<>();

        // int i=0;

        // while(i<s.length())
        // {
        //     if(s.charAt(i)=='#')
        //     {
        //         if(!l1.isEmpty())
        //             l1.remove(l1.size()-1);
        //     }
        //     else
        //     {
        //         l1.add(s.charAt(i));
        //     }
        //     i++;
        // }

        // i=0;

        // while(i<t.length())
        // {
        //     if(t.charAt(i)=='#')
        //     {
        //         if(!l2.isEmpty())
        //             l2.remove(l2.size()-1);
        //     }
        //     else
        //     {
        //         l2.add(t.charAt(i));
        //     }
        //     i++;
        // }

        // return l1.equals(l2);
     

        int Skips=0,Skipt=0;
        int i=s.length()-1,j=t.length()-1;

        while(i>=0 || j>=0)
        {
            while(i>=0)
            {
                if(s.charAt(i)=='#')
                {
                    Skips++;
                    i--;
                }
                else if(Skips>0)
                {
                    Skips--;
                    i--;
                }
                else
                    break;
            }

            while(j>=0)
            {
                if(t.charAt(j)=='#')
                {
                    Skipt++;
                    j--;
                }
                else if(Skipt>0)
                {
                    Skipt--;
                    j--;
                }
                else
                    break;
            }

            if(i>=0 && j>=0 && s.charAt(i)!=t.charAt(j))
                return false;

            if((i>=0)!=(j>=0))
                return false;

            i--;
            j--;
        }

        return true;
    }
}


