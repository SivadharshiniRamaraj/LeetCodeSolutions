class Solution {
    public int totalFruit(int[] fruits) {
        int left=0,max=0;
        HashMap<Integer,Integer> h=new HashMap<>();
        for(int i=0;i<fruits.length;i++)
        {
         h.put(fruits[i],h.getOrDefault(fruits[i],0)+1);
         while(h.size()>=3)
         {
            h.put(fruits[left],h.get(fruits[left])-1);
            if(h.get(fruits[left])==0)
            {
                h.remove(fruits[left]);
            }
            left++;
         }
         max=Math.max(max,i-left+1);
        }
        return max;
    }
}