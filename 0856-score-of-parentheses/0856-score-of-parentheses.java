class Solution {
    public int scoreOfParentheses(String s) {

        Stack<Integer> st = new Stack<>();
        st.push(0);
        for(int i=0; i<s.length(); i++)
        {
            char x = s.charAt(i);
            if(x=='(')
            {
                st.push(0);
            }
            else
            {
                int inner= st.pop();
                int curr;
                if(inner == 0)
                {
                    curr = 1;
                }
                else
                {
                    curr = 2*inner;
                }
                int outer = st.pop();
                st.push(outer+curr);
            }
        }
        return st.pop();
    }
}