class Solution {
    public int minLength(String s) {
        
        Stack<Character> st = new Stack<>();
        for(char x : s.toCharArray())
        {
            if(!st.isEmpty())
            {
                if(st.peek() == 'A' && x == 'B')
                {
                    st.pop();
                    continue;
                }
                else if(st.peek() == 'C' && x == 'D')
                {
                    st.pop();
                    continue;
                }
            }
            st.push(x);
        }
        StringBuilder sb = new StringBuilder();
        for(char y : st)
        {
            sb.append(y);
        }
        String res = sb.toString();
        return res.length();
    }
}