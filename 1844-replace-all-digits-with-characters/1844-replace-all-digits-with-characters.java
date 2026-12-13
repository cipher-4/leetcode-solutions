class Solution {
    public String replaceDigits(String s) {

        char [] temp = s.toCharArray();
        for(int i=0; i<temp.length; i++)
        {
            if(Character.isDigit(temp[i]))
            {
                temp[i] = fun(temp[i-1], temp[i]-'0');
            }
        }
        return new String(temp);
    }
    static char fun(char x, int num)
    {
        int xval = x;
        int nval = xval + num;
        return (char) nval;
    }
}