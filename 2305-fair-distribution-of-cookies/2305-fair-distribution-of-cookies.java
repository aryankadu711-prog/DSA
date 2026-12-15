class Solution {
    int result = Integer.MAX_VALUE;

    public int distributeCookies(int[] cookies, int k) {
        int children[] = new int[k];
        solve(cookies, 0, k, children);
        return result;
    }

    public void solve(int[] cookies, int idx, int k, int children[]) {
        if (idx == cookies.length) {
            int ans = 0;
            for (int i = 0; i < k; i++) {
                ans = Math.max(ans, children[i]);
            }
            result = Math.min(ans, result);
            return;
        }
        for (int j = 0; j < k; j++) {
            children[j] += cookies[idx];
            solve(cookies, idx + 1, k, children);
            children[j]-=cookies[idx];
        }

    }
}