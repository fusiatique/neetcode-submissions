class Solution {
    public int lengthOfLongestSubstring(String s) {
        if (s.isEmpty()) return 0;
        // left pointer, right pointer
        int l = 0, r = 1;
        int max = 1;
        Set<Character> set = new HashSet<>();
        set.add(s.charAt(0));
        // while window hasn't reached the end
        while (r < s.length()) {
            // keep extending window until duplicate appears
            while (r < s.length() && !set.contains(s.charAt(r))) {
                set.add(s.charAt(r++));
            }
            // duplicate or the end
            max = Math.max(max, r - l);
            if (r == s.length()) continue;
            while (s.charAt(l) != s.charAt(r)) {
                set.remove(s.charAt(l++));
                if (l >= s.length()) break;
            }
            l++;
            r++;
        }
        return max;
    }
}
