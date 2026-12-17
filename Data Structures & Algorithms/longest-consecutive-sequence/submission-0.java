class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 0) return 0;
        Set<Integer> set = new HashSet<>();
        for (int i: nums) set.add(i);
        int max = 1;
        for (int i: nums) {
            if (set.contains(i-1)) continue;
            else {
                int current = 1;
                int pointer = i;
                while (set.contains(pointer+1)) {
                    current++;
                    pointer++;
                }
                if (current > max) max = current;
            }
        }
        return max;
    }
}
