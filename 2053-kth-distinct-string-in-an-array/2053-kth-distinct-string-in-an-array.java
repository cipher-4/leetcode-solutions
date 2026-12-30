class Solution {
    public String kthDistinct(String[] arr, int k) {

        Map<String,Integer> m = new HashMap<>();
        for(String x : arr)
        {
            m.put(x,m.getOrDefault(x,0)+1);
        }
        int c=0;
        for(String y : arr)
        {
            int curr = m.get(y);
            if(curr == 1)
            {
                c++;
            }
            if(c==k)
            {
                return y;
            }
        }
        return "";
    }
}