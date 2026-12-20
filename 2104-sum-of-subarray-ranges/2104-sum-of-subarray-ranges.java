
class Solution {

    private int[] getNSL(int[] arr, int n) {
        int[] result = new int[n];
        Deque<Integer> st = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && arr[st.peek()] > arr[i])
                st.pop();

            result[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }
        return result;
    }
    private int[] getNSR(int[] arr, int n) {
        int[] result = new int[n];
        Deque<Integer> st = new ArrayDeque<>();

        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && arr[st.peek()] >= arr[i])
                st.pop();

            result[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }

        return result;
    }
    private int[] getNGL(int[] arr, int n) {
        int[] result = new int[n];
        Deque<Integer> st = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && arr[st.peek()] < arr[i])
                st.pop();

            result[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }

        return result;
    }
    private int[] getNGR(int[] arr, int n) {
        int[] result = new int[n];
        Deque<Integer> st = new ArrayDeque<>();

        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && arr[st.peek()] <= arr[i])
                st.pop();

            result[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }
        return result;
    }
    private long sumSubarrayMins(int[] arr, int n) {
        int[] NSL = getNSL(arr, n);
        int[] NSR = getNSR(arr, n);

        long sum = 0;

        for (int i = 0; i < n; i++) {
            long left = i - NSL[i];
            long right = NSR[i] - i;

            sum += (long) arr[i] * left * right;
        }

        return sum;
    }

    private long sumSubarrayMaxs(int[] arr, int n) {
        int[] NGL = getNGL(arr, n);
        int[] NGR = getNGR(arr, n);

        long sum = 0;

        for (int i = 0; i < n; i++) {
            long left = i - NGL[i];
            long right = NGR[i] - i;

            sum += (long) arr[i] * left * right;
        }

        return sum;
    }

    public long subArrayRanges(int[] nums) {
        int n = nums.length;

        return sumSubarrayMaxs(nums, n) - sumSubarrayMins(nums, n);
    }
}
