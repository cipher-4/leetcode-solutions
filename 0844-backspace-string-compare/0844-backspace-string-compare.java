class Solution {
    public boolean backspaceCompare(String s, String t) {
        
        Stack<Character> st = new Stack<>();
        for(char x : s.toCharArray())
        {
            if(x == '#')
            {
                if(!st.isEmpty())
                {
                    st.pop();
                }
            }
            else
            {
                st.push(x);
            }
        }
        StringBuilder sb1 = new StringBuilder();
        for(char a : st)
        {
            sb1.append(a);
        }
        String s1 = sb1.toString();

        Stack<Character> sp = new Stack<>();
        for(char y : t.toCharArray())
        {
            if(y == '#')
            {
                if(!sp.isEmpty())
                {
                    sp.pop();
                }
            }
            else
            {
                sp.push(y);
            }
        }
        StringBuilder sb2 = new StringBuilder();
        for(char b : sp)
        {
            sb2.append(b);
        }
        String s2 = sb2.toString();

        return s1.equals(s2);
    }
}