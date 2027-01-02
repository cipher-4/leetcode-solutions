class Solution {
    public int secondHighest(String s) {

        int c=0;
        Set<Integer> st = new HashSet<>();
        for(char x : s.toCharArray())
        {
            if(Character.isDigit(x))
            {
                st.add(x-'0');
            }
        }
        ArrayList<Integer> l = new ArrayList<>(st);
        Collections.sort(l,Collections.reverseOrder());

        for(int x=0; x<l.size(); x++)
        {
            if(x== 1)
            {
                return l.get(x);
            }
        }

        return -1;
    }
}