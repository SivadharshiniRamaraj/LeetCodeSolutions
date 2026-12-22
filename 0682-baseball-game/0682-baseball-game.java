
class Solution {
    public int calPoints(String[] operations) {

        Stack<Integer> st = new Stack<>();

        for (String op : operations) {

            if (op.equals("+")) {
                int top = st.pop();
                int second = st.peek();

                int sum = top + second;

                st.push(top);
                st.push(sum);
            }

            else if (op.equals("D")) {
                st.push(st.peek() * 2);
            }

            else if (op.equals("C")) {
                st.pop();
            }

            else {
                st.push(Integer.parseInt(op));
            }
        }

        int total = 0;

        for (int score : st) {
            total += score;
        }

        return total;
    }
}
