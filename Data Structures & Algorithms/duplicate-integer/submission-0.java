class Solution {
    public boolean hasDuplicate(int[] nums) {
        Map<Integer, Boolean> m = new HashMap<>();
        for (int i: nums) {
            if (m.getOrDefault(i, false)) {
                return true;
            }
            m.put(i, true);
        }
        return false;
    }
}