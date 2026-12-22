class Solution {
    public int minDeletion(String s, int k) {
        int arr[] = new int[26];
        for (int i = 0; i < s.length(); i++) {
            arr[s.charAt(i) - 'a']++;
        }
        int count = 0;
        for (int i = 0; i < 26; i++) {
            if (arr[i] > 0) {
                count++;
            }
        }
        Arrays.sort(arr);

        int delete = 0;
        int remove = count - k;
        for (int i = 0; i < 26 && remove > 0; i++) {
            if (arr[i] > 0) {
                delete += arr[i];
                remove--;
            }
        }

        return delete;
    }
}