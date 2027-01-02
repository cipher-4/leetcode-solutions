class Solution {
    public int secondHighest(String s) {

        int fir=-1;
        int sec=-1;

        for(char x : s.toCharArray())
        {
            if(Character.isDigit(x))
            {
                int n = x-'0';
                if(n>fir)
                {
                    sec=fir;
                    fir=n;
                }
                else if(n<fir && n>sec)
                {
                    sec=n;
                }
            }
        }
        return sec;
    }
}