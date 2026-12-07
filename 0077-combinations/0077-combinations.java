class Solution {
    public List<List<Integer>> combine(int n, int k) {
        
        int [] arr = new int[n];
        for(int i=0; i<n; i++)
        {
            arr[i] = i+1;
        }
        List<List<Integer>> res = new ArrayList<>();
    
        sub(0,arr,k,new ArrayList<>(),res);

        return res;
    }
    static void sub(int ind, int [] arr, int k, List<Integer> l,List<List<Integer>> res)
    {
        if(l.size() == k)
        {
            res.add(new ArrayList<>(l));
            return;

        }
        if(ind == arr.length)
        {
            return;
        }
        l.add(arr[ind]);
        sub(ind+1,arr,k,l,res);
        l.remove(l.size()-1);
        sub(ind+1,arr,k,l,res);
    }
}