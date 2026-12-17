class Solution {
    public int longestConsecutive(int[] nums) {
        Map<Integer, Integer> m = new HashMap<>();
        int longest = 0;

        for (int i: nums) {
            // if new number
            if (!m.containsKey(i)) {
                // put into map length of adjacents + 1 (itself)
                m.put(i, m.getOrDefault(i-1, 0) + m.getOrDefault(i+1, 0) + 1);
                // update ends of new joint sequence if required
                m.put(i - m.getOrDefault(i-1, 0), m.get(i));
                m.put(i + m.getOrDefault(i+1, 0), m.get(i));
                longest = Math.max(longest, m.get(i));
            }
        }
        return longest;
    }
}
