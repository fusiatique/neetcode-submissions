class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, List<Integer>> m = new HashMap<>();
         for (int i = 0; i < nums.length; i++) {
            List<Integer> l = m.getOrDefault(nums[i], new ArrayList<Integer>());
            l.add(i);
            m.put(nums[i], l);
        }
        for (int i = 0; i < nums.length; i++) {
            int next = target - nums[i];
            if (next == nums[i]) {
                if (m.getOrDefault(nums[i], new ArrayList<Integer>()).size() > 1) {
                    List<Integer> l = m.get(nums[i]);
                    return new int[]{l.getFirst(), l.getLast()};
                }
            } else if (m.getOrDefault(next, new ArrayList<Integer>()).size() != 0) {
                return new int[]{i, m.get(next).getFirst()};
            }
        }
        return new int[]{0, 0};
    }
}
