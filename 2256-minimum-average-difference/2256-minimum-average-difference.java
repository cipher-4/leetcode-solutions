class Solution {
    public int minimumAverageDifference(int[] nums) {
        
        int n = nums.length;
        long [] pref = new long[n];
        long total=nums[0];

        pref[0] = nums[0];
        for(int i=1; i<n; i++)
        {
            pref[i] = pref[i-1] + nums[i];
            total += nums[i];
        }

        long [] diff = new long[n];

        for(int i=0; i<n; i++)
        {

            long left = pref[i];
            long right = total-left;

            long leftavg = left/(i+1);
            long rightavg = 0;

            if(i!=n-1)
            {
                rightavg = right/(n-i-1);
            }

            diff[i] = Math.abs(leftavg-rightavg);
        }
        long min = Long.MAX_VALUE;
        int ans=0;
        for(int i=0; i<n; i++)
        {
            if(diff[i] < min)
            {
                min=diff[i];
                ans=i;
            }
        }
        return ans;
    }
}