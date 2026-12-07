class Solution {
    public List<List<Integer>> permute(int[] nums) {

        boolean [] f = new boolean[nums.length];
        List<List<Integer>> res = new ArrayList<>();
        fun(nums,f,new ArrayList<>(),res);

        return res;
        
    }
    static void fun(int [] arr, boolean [] f , List<Integer> l , List<List<Integer>> res)
    {
        if(l.size() == arr.length)
        {
            res.add(new ArrayList<>(l));
            return;
        }

        for(int i=0; i<arr.length; i++)
        {
            if(!f[i])
            {
                l.add(arr[i]);
                f[i] = true;

                fun(arr,f,l,res);

                l.remove(l.size()-1);
                f[i] = false;
            }
        }

    }
}