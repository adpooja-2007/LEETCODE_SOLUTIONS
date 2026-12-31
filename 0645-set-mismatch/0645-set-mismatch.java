class Solution {
    public int[] findErrorNums(int[] nums) {
        int n = nums.length;
        boolean[] vis = new boolean[n + 1];
        int dup = -1;
        int mis = -1;
        for (int x : nums) {
            if (vis[x]) {
                dup = x;
            }
            vis[x] = true;
        }
        for (int i = 1; i <= n; i++) {
            if (!vis[i]) {
                mis = i;
                break;
            }
        }
        return new int[]{dup, mis};
    }
}
