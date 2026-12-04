class Solution {
    public boolean isSubsequence(String s, String t) {

        int l =0;
        int r=0;

        boolean valid = false;

        while(l<s.length() && r<t.length())
        {
            if(t.charAt(r) == s.charAt(l))
            {
                valid = true;
                l++;
            }
            r++;
        }

        return l==s.length();
    }
}