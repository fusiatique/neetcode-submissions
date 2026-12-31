class Solution {
    public int characterReplacement(String s, int k) {
        // if string is one one character, return one
        if (s.length() == 1) return 1;
        // if k is more than length of string, return length of string
        if (k >= s.length() - 1) return s.length();

        Set<Character> set = new HashSet<>();
        for (char c: s.toCharArray()) {
            set.add(c);
        }
        
        // starting window
        int max = 0;

        for (char c: set) {
            int count = 0, l = 0;
            // starting index
            for (int r = 0; r < s.length(); r++) {
                if (s.charAt(r) == c) {
                    count++;
                }

                // window size: r - l + 1
                while ((r - l + 1) - count > k) {
                    if (s.charAt(l) == c) {
                        count--;
                    }
                    l++;
                }

                max = Math.max(max, r - l + 1);
            }
        }

        return max;
    }
}
