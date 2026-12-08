class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> m = new HashMap<>();
        for (int i: nums) {
            m.put(i, m.getOrDefault(i, 0)+1);
        }
        List<Integer> distinct = new ArrayList<>(m.keySet());
        distinct.sort((a, b) -> m.get(b) - m.get(a));
        return distinct.subList(0, k)
                       .stream()
                       .mapToInt(Integer::intValue)
                       .toArray();
    }
}
