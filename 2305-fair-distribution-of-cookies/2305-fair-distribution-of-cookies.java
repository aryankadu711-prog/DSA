class Solution {
    int ans = Integer.MAX_VALUE;

    public int distributeCookies(int[] cookies, int k) {
        int[] sides = new int[k];

        helper(cookies, sides, 0, k);
        return ans;
    }

    public void helper(int[] nums, int[] sides, int index, int k) {
        if (index == nums.length) {
            int max = Integer.MIN_VALUE;
            for (int i = 0; i < k; i++) {
                max = Math.max(max, sides[i]);
            }
            ans = Math.min(ans, max);
            return;
        }

        int cookie = nums[index];

        for (int i = 0; i < k; i++) {

            sides[i] += cookie;

            helper(nums, sides, index + 1, k);

            sides[i] -= cookie;

            if (sides[i] == 0)
                break;

        }

    }

}