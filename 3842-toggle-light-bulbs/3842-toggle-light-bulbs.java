class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        
        boolean [] on = new boolean[101];
        ArrayList<Integer> res = new ArrayList<>();

        for(int x : bulbs)
        {
            on[x] = !on[x];
        }
        for(int i=1; i<=100; i++)
        {
            if(on[i])
            {
                res.add(i);
            }
        }
        return res;
    }
}