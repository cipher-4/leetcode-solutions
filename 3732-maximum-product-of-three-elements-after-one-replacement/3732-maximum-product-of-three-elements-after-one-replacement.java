class Solution {
    public long maxProduct(int[] nums) {

        long m1=0;
        long m2=0;

        for(int ch : nums)
        {
            long x = Math.abs((long)ch);
            if(x>m1)
            {
                m2 = m1;
                m1 = x;
            }
            else if(x>m2)
            {
                m2=x;
            }
        }
        return m1*m2*100000L;
    }
}