import java.util.Stack;

class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Stack<Integer> st = new Stack<>();
        int[] map = new int[10001];
        for (int i = 0; i < nums2.length; i++) {
            int curr = nums2[i];
            while (!st.isEmpty() && st.peek() < curr) {
                map[st.pop()] = curr;
            }
            st.push(curr);
        }

        int[] res = new int[nums1.length];
        for (int i = 0; i < nums1.length; i++) {
            int ans = map[nums1[i]];
            if (ans == 0) {
                res[i] = -1;
            } else {
                res[i] = ans;
            }
        }

        return res;
    }
}
