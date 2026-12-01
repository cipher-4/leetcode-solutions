class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {

        long low =0;
        long high = 2*1000000000;

        long ans=0;

        while(low <= high)
        {
            long mid = low+(high-low)/2;

            if(count(a,b,c,mid) >= n)
            {
                ans = mid;
                high = mid-1;
            }
            else
            {
                low = mid+1;
            }
        }
        return (int)ans;
        
    }
    static long count(long a , long b, long c, long n)
    {
        long cA = n/a;
        long cB = n/b;
        long cC = n/c;

        long lcmAB = lcm(a,b);
        long lcmBC = lcm(b,c);
        long lcmAC = lcm(a,c);

        long lcmABC = lcm(lcmAB, c);

        return cA + cB + cC - (n/lcmAB) - (n/lcmBC) - (n/lcmAC) + (n/lcmABC);

    }

    static long lcm(long a, long b)
    {
        return (a/gcd(a,b))*b;
    }

    static long gcd(long a , long b)
    {
        while(b != 0)
        {
            long temp = b;
            b = a%b;
            a = temp;
        }
        return a;
    }
}