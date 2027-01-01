class Solution {
    public int characterReplacement(String s, int k) {

        Map<Character, Integer> m = new HashMap<>();
        
        // starting window
        int max = 0;

        int maxf = 0, l = 0;
        // starting index
        for (int r = 0; r < s.length(); r++) {
            m.put(s.charAt(r), m.getOrDefault(s.charAt(r), 0)+1);
            maxf = Math.max(maxf, m.get(s.charAt(r)));

            // window size: r - l + 1
            while ((r - l + 1) - maxf > k) {
                m.put(s.charAt(l), m.get(s.charAt(l)) - 1);
                l++;
            }

            max = Math.max(max, r - l + 1);
        }

        return max;
    }
}
