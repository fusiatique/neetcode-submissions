class Solution {
    public boolean isAnagram(String s, String t) {
        // memory efficient method
        // char[] sa = s.toCharArray();
        // char[] ta = t.toCharArray();
        // Arrays.sort(sa);
        // Arrays.sort(ta);
        // return Arrays.equals(sa, ta);

        // time efficient method
        if (s.length() != t.length()) return false;
        Map<Character, Integer> m = new HashMap<>();
        for (char c: s.toCharArray()) {
            m.put(c, m.getOrDefault(c, 0)+1);
        }
        for (char c: t.toCharArray()) {
            m.put(c, m.getOrDefault(c, 0)-1);
        }
        for (int i: m.values()) {
            if (i != 0) return false;
        }
        return true;
    }
}
