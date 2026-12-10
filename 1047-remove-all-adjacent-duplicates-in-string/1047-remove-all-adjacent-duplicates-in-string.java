class Solution {
    public String removeDuplicates(String s) {

        Stack<Character> st = new Stack<>();
        for(char x : s.toCharArray())
        {
            if(!st.isEmpty())
            {
                if(st.peek() == x)
                {
                    st.pop();
                }
                else
                {
                    st.push(x);
                }
            }
            else
            {
                st.push(x);
            }
            
        }
        StringBuilder sb = new StringBuilder();
        for(char y : st)
        {
            sb.append(y);
        }
        return sb.toString();
    }
}