class Solution {
    public String removeKdigits(String num, int k) {
        Stack<Integer> st = new Stack<>();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < num.length(); i++) {
            int a = num.charAt(i) - '0';

            while (!st.isEmpty() && st.peek() > a && k > 0) {
                st.pop();
                k--;
            }

            st.push(a);
        }

        while (k > 0) {
            st.pop();
            k--;
        }

        while (!st.isEmpty()) {
            sb.append(st.pop());
        }

        sb.reverse();

        int i = 0;
        while (i < sb.length() && sb.charAt(i) == '0') {
            i++;
        }

        String ans = sb.substring(i);
        return ans.isEmpty() ? "0" : ans;
    }
}