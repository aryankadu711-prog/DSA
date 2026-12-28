class Solution {
    public String minWindow(String s, String t) {
        if (s.length() < t.length()) return "";
        int m = t.length();
        int l = 0, r = 0;
        int cnt = 0;
        int minlen = Integer.MAX_VALUE;
        int sIndex = 0;
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < m; i++) {
            char ch = t.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        while (r < s.length()) {
            char ch = s.charAt(r);
            if (map.containsKey(ch) && map.get(ch) > 0) {
                cnt++;
            }
            if (map.containsKey(ch)) {
                map.put(ch, map.get(ch) - 1);
            }
            while (cnt == m) {
                if (r - l + 1 < minlen) {
                    minlen = r - l + 1;
                    sIndex = l;
                }
                char left = s.charAt(l);
                if (map.containsKey(left)) {
                    map.put(left, map.get(left) + 1);
                    if (map.get(left) > 0) {
                        cnt--;
                    }
                }
                l++;
            }

            r++;
        }

        if (minlen == Integer.MAX_VALUE) return "";

        return s.substring(sIndex, sIndex + minlen);
    }
}