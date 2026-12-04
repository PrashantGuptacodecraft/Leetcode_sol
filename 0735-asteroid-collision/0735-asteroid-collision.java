class Solution {
    public int[] asteroidCollision(int[] a) {

        Stack<Integer> st = new Stack<>();

        for(int i=0; i<a.length; i++) {

            boolean alive = true;

            while(!st.isEmpty() && st.peek()>0 && a[i]<0) {

                if(st.peek() > Math.abs(a[i])) {
                    alive = false;
                    break;
                }

                else if(st.peek() + a[i] == 0) {
                    st.pop();
                    alive = false;
                    break;
                }

                else {
                    st.pop();
                }
            }

            if(alive) {
                st.push(a[i]);
            }
        }

        int[] ans = new int[st.size()];

        for(int i=0; i<ans.length; i++) {
            ans[i] = st.get(i);
        }

        return ans;
    }
}